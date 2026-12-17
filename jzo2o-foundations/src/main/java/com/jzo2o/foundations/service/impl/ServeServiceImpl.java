package com.jzo2o.foundations.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jzo2o.api.foundations.dto.response.ServeAggregationResDTO;
import com.jzo2o.common.constants.MqConstants;
import com.jzo2o.common.expcetions.ForbiddenOperationException;
import com.jzo2o.common.model.PageResult;
import com.jzo2o.foundations.constants.IndexConstants;
import com.jzo2o.foundations.constants.RedisConstants;
import com.jzo2o.foundations.enums.FoundationStatusEnum;
import com.jzo2o.foundations.mapper.RegionMapper;
import com.jzo2o.foundations.mapper.ServeItemMapper;
import com.jzo2o.foundations.mapper.ServeMapper;
import com.jzo2o.foundations.model.domain.Region;
import com.jzo2o.foundations.model.domain.Serve;
import com.jzo2o.foundations.model.domain.ServeItem;
import com.jzo2o.foundations.model.domain.ServeSearch;
import com.jzo2o.foundations.model.dto.ServeSyncMsg;
import com.jzo2o.foundations.model.dto.request.ServePageQueryReqDTO;
import com.jzo2o.foundations.model.dto.request.ServeUpsertReqDTO;
import com.jzo2o.foundations.model.dto.response.ServeResDTO;
import com.jzo2o.foundations.service.IServeService;
import com.jzo2o.rabbitmq.client.RabbitClient;
import com.jzo2o.mysql.utils.PageHelperUtils;
import org.elasticsearch.action.bulk.BulkRequest;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.common.xcontent.XContentType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 区域服务 服务实现类
 * </p>
 *
 * @author itcast
 * @since 2023-07-03
 */
@Service
public class ServeServiceImpl extends ServiceImpl<ServeMapper, Serve> implements IServeService {
    @Resource
    private RegionMapper regionMapper;
    @Resource
    private ServeItemMapper serveItemMapper;
    @Resource
    private RabbitClient rabbitClient;

    /**
     * 区域服务批量新增
     *
     * @param serveUpsertReqDTOList 服务新增参数列表
     */
    @Override
    @Transactional
    public void batchAdd(List<ServeUpsertReqDTO> serveUpsertReqDTOList) {
        //1.基础校验：参数列表不能为空，服务项id、区域id、价格不能为空
        if (CollUtil.isEmpty(serveUpsertReqDTOList)) {
            throw new ForbiddenOperationException("请选择要添加的服务");
        }
        for (ServeUpsertReqDTO serveUpsertReqDTO : serveUpsertReqDTOList) {
            if (ObjectUtil.isNull(serveUpsertReqDTO.getServeItemId())
                    || ObjectUtil.isNull(serveUpsertReqDTO.getRegionId())
                    || ObjectUtil.isNull(serveUpsertReqDTO.getPrice())) {
                throw new ForbiddenOperationException("服务项id、区域id、价格不能为空");
            }
        }

        //2.按区域id分组，便于按区域处理
        Map<Long, List<ServeUpsertReqDTO>> regionMap = serveUpsertReqDTOList.stream()
                .collect(Collectors.groupingBy(ServeUpsertReqDTO::getRegionId));

        //3.批量查询区域信息，校验区域是否存在
        List<Region> regionList = regionMapper.selectBatchIds(regionMap.keySet());
        Map<Long, Region> regionIdToRegion = regionList.stream()
                .collect(Collectors.toMap(Region::getId, Function.identity()));
        for (Long regionId : regionMap.keySet()) {
            if (!regionIdToRegion.containsKey(regionId)) {
                throw new ForbiddenOperationException("区域不存在");
            }
        }

        //4.校验同一区域下的服务项是否重复（既校验数据库已存在的，也校验本次请求内部的重复）
        Set<String> existKeys = lambdaQuery().in(Serve::getRegionId, regionMap.keySet()).list().stream()
                .map(serve -> buildUniqueKey(serve.getRegionId(), serve.getServeItemId()))
                .collect(Collectors.toSet());
        Set<String> reqKeys = new HashSet<>();
        for (ServeUpsertReqDTO serveUpsertReqDTO : serveUpsertReqDTOList) {
            String uniqueKey = buildUniqueKey(serveUpsertReqDTO.getRegionId(), serveUpsertReqDTO.getServeItemId());
            if (existKeys.contains(uniqueKey)) {
                throw new ForbiddenOperationException("该区域已存在该服务项");
            }
            if (!reqKeys.add(uniqueKey)) {
                throw new ForbiddenOperationException("请求参数中存在重复的服务项");
            }
        }

        //5.组装区域服务数据：城市编码取区域信息，售卖状态默认为草稿，默认为非热门
        List<Serve> serveList = serveUpsertReqDTOList.stream().map(serveUpsertReqDTO -> {
            Serve serve = BeanUtil.toBean(serveUpsertReqDTO, Serve.class);
            serve.setCityCode(regionIdToRegion.get(serveUpsertReqDTO.getRegionId()).getCityCode());
            serve.setSaleStatus(FoundationStatusEnum.INIT.getStatus());
            serve.setIsHot(0);
            return serve;
        }).collect(Collectors.toList());

        //6.批量保存
        saveBatch(serveList);
    }

    /**
     * 区域服务分页查询
     *
     * @param servePageQueryReqDTO 服务分页查询参数
     * @return 分页结果
     */
    @Override
    public PageResult<ServeResDTO> page(ServePageQueryReqDTO servePageQueryReqDTO) {
        //区域id必填
        if (ObjectUtil.isNull(servePageQueryReqDTO.getRegionId())) {
            throw new ForbiddenOperationException("区域id不能为空");
        }
        return PageHelperUtils.selectPage(servePageQueryReqDTO,
                () -> baseMapper.queryList(servePageQueryReqDTO.getRegionId()));
    }

    /**
     * 区域服务价格修改
     *
     * @param id    服务id
     * @param price 价格
     */
    @Override
    @CachePut(value = RedisConstants.CacheName.SERVE, key = "#id", cacheManager = RedisConstants.CacheManager.ONE_DAY)
    public Serve updatePrice(Long id, BigDecimal price) {
        //校验服务是否存在
        Serve serve = baseMapper.selectById(id);
        if (ObjectUtil.isNull(serve)) {
            throw new ForbiddenOperationException("服务不存在");
        }
        //只更新价格字段
        Serve updateServe = new Serve();
        updateServe.setId(id);
        updateServe.setPrice(price);
        baseMapper.updateById(updateServe);
        return baseMapper.selectById(id);
    }

    /**
     * 区域服务上架
     *
     * @param id 服务id
     */
    @Override
    @CachePut(value = RedisConstants.CacheName.SERVE, key = "#id", cacheManager = RedisConstants.CacheManager.ONE_DAY)
    public Serve onSale(Long id) {
        //1.校验服务是否存在
        Serve serve = baseMapper.selectById(id);
        if (ObjectUtil.isNull(serve)) {
            throw new ForbiddenOperationException("服务不存在");
        }
        //2.校验服务项是否存在且已启用
        ServeItem serveItem = serveItemMapper.selectById(serve.getServeItemId());
        if (ObjectUtil.isNull(serveItem)
                || !ObjectUtil.equal(FoundationStatusEnum.ENABLE.getStatus(), serveItem.getActiveStatus())) {
            throw new ForbiddenOperationException("服务项不存在或未启用");
        }
        //3.更新售卖状态为上架
        Serve updateServe = new Serve();
        updateServe.setId(id);
        updateServe.setSaleStatus(FoundationStatusEnum.ENABLE.getStatus());
        baseMapper.updateById(updateServe);
        //4.上架成功后发送消息，通知搜索服务同步es
        rabbitClient.sendMsg(MqConstants.Exchanges.SERVE, MqConstants.RoutingKeys.SERVE_SYNC,
                new ServeSyncMsg(id, FoundationStatusEnum.ENABLE.getStatus()));
        return baseMapper.selectById(id);
    }

    /**
     * 区域服务下架
     *
     * @param id 服务id
     */
    @Override
    @CacheEvict(value = RedisConstants.CacheName.SERVE, key = "#id")
    public void offSale(Long id) {
        //1.校验服务是否存在
        Serve serve = baseMapper.selectById(id);
        if (ObjectUtil.isNull(serve)) {
            throw new ForbiddenOperationException("服务不存在");
        }
        //2.更新售卖状态为下架
        Serve updateServe = new Serve();
        updateServe.setId(id);
        updateServe.setSaleStatus(FoundationStatusEnum.DISABLE.getStatus());
        baseMapper.updateById(updateServe);
        //3.下架成功后发送消息，通知搜索服务删除es索引
        rabbitClient.sendMsg(MqConstants.Exchanges.SERVE, MqConstants.RoutingKeys.SERVE_SYNC,
                new ServeSyncMsg(id, FoundationStatusEnum.DISABLE.getStatus()));
    }

    /**
     * 区域服务设置热门
     *
     * @param id 服务id
     */
    @Override
    public void onHot(Long id) {
        //1.校验服务是否存在
        Serve serve = baseMapper.selectById(id);
        if (ObjectUtil.isNull(serve)) {
            throw new ForbiddenOperationException("服务不存在");
        }
        //2.更新为热门，并记录更新为热门的时间戳
        Serve updateServe = new Serve();
        updateServe.setId(id);
        updateServe.setIsHot(1);
        updateServe.setHotTimeStamp(System.currentTimeMillis());
        baseMapper.updateById(updateServe);
    }

    /**
     * 区域服务取消热门
     *
     * @param id 服务id
     */
    @Override
    public void offHot(Long id) {
        //1.校验服务是否存在
        Serve serve = baseMapper.selectById(id);
        if (ObjectUtil.isNull(serve)) {
            throw new ForbiddenOperationException("服务不存在");
        }
        //2.取消热门
        Serve updateServe = new Serve();
        updateServe.setId(id);
        updateServe.setIsHot(0);
        baseMapper.updateById(updateServe);
    }

    /**
     * 区域服务删除
     *
     * @param id 服务id
     */
    @Override
    public void deleteById(Long id) {
        //1.校验服务是否存在
        Serve serve = baseMapper.selectById(id);
        if (ObjectUtil.isNull(serve)) {
            throw new ForbiddenOperationException("服务不存在");
        }
        //2.上架状态不可删除
        if (ObjectUtil.equal(FoundationStatusEnum.ENABLE.getStatus(), serve.getSaleStatus())) {
            throw new ForbiddenOperationException("服务上架中，不可删除");
        }
        //3.删除服务
        baseMapper.deleteById(id);
    }

    /**
     * 根据区域id和售卖状态统计服务数量
     *
     * @param regionId   区域id
     * @param saleStatus 售卖状态
     * @return 服务数量
     */
    @Override
    public int queryServeCountByRegionIdAndSaleStatus(Long regionId, Integer saleStatus) {
        return baseMapper.selectCount(Wrappers.<Serve>lambdaQuery()
                .eq(Serve::getRegionId, regionId)
                .eq(Serve::getSaleStatus, saleStatus));
    }

    /**
     * 根据服务项id和售卖状态统计服务数量
     *
     * @param serveItemId 服务项id
     * @param saleStatus  售卖状态
     * @return 服务数量
     */
    @Override
    public int queryServeCountByServeItemIdAndSaleStatus(Long serveItemId, Integer saleStatus) {
        return baseMapper.selectCount(Wrappers.<Serve>lambdaQuery()
                .eq(Serve::getServeItemId, serveItemId)
                .eq(Serve::getSaleStatus, saleStatus));
    }

    /**
     * 构建区域id + 服务项id的唯一标识，用于重复校验
     */
    private String buildUniqueKey(Long regionId, Long serveItemId) {
        return regionId + ":" + serveItemId;
    }

    @Override
    @Cacheable(value = RedisConstants.CacheName.SERVE,key="#id",cacheManager = RedisConstants.CacheManager.ONE_DAY)
    public Serve queryServeByIdCache(Long id) {
        return getById(id);
    }

    @Override
    public ServeAggregationResDTO findById(Long id) {
        return baseMapper.queryServeAggregationById(id);
    }

    @Autowired
    private ServeMapper serveMapper;
    @Autowired
    private RestHighLevelClient highLevelClient;

    @Override
    public void loadAllServeToEs() throws IOException {
        List<ServeSearch> serveSearches = serveMapper.loadAllServes();
        if (CollectionUtil.isEmpty(serveSearches)) {
            return;
        }
        BulkRequest bulkRequest = new BulkRequest(IndexConstants.SERVE);
        for (ServeSearch serveSearch : serveSearches) {
            IndexRequest indexRequest = new IndexRequest()
                    .id(serveSearch.getId() + "")
                    .source(JSONUtil.toJsonStr(serveSearch), XContentType.JSON);
            bulkRequest.add(indexRequest);
        }
        highLevelClient.bulk(bulkRequest, RequestOptions.DEFAULT);
    }
}
