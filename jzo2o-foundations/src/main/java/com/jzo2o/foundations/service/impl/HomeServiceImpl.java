package com.jzo2o.foundations.service.impl;

import com.jzo2o.foundations.constants.RedisConstants;
import com.jzo2o.foundations.mapper.ServeMapper;
import com.jzo2o.foundations.model.dto.response.ServeAggregationSimpleResDTO;
import com.jzo2o.foundations.model.dto.response.ServeAggregationTypeSimpleResDTO;
import com.jzo2o.foundations.model.dto.response.ServeCategoryResDTO;
import com.jzo2o.foundations.model.dto.response.ServeSimpleResDTO;
import com.jzo2o.foundations.service.IHomeService;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 门户首页信息查询 服务实现类
 * </p>
 *
 * @author itcast
 */
@Service
public class HomeServiceImpl implements IHomeService {

    @Resource
    private ServeMapper serveMapper;

    /**
     * 根据区域id查询首页服务分类及服务项（最多2个分类，每类最多4个服务项）
     *
     * @param regionId 区域id
     * @return 首页服务分类列表
     */
    @Override
    @Cacheable(value = RedisConstants.CacheName.SERVE_ICON, key = "#regionId", cacheManager = RedisConstants.CacheManager.FOREVER)
    public List<ServeCategoryResDTO> getCategoryByRegionId(Long regionId) {
        List<ServeCategoryResDTO> list = serveMapper.findServeIconCategoryByRegionId(regionId);
        if (CollectionUtils.isEmpty(list)) {
            return new ArrayList<>();
        }
        // 首页只展示前2个服务分类
        int size = list.size() > 2 ? 2 : list.size();
        list = list.stream().limit(size).collect(Collectors.toList());
        // 每个服务分类只展示前4个服务项
        for (ServeCategoryResDTO serveCategoryResDTO : list) {
            List<ServeSimpleResDTO> serveResDTOList = serveCategoryResDTO.getServeResDTOList();
            size = serveResDTOList.size() > 4 ? 4 : serveResDTOList.size();
            serveCategoryResDTO.setServeResDTOList(serveResDTOList.stream().limit(size).collect(Collectors.toList()));
        }
        return list;
    }

    /**
     * 根据区域id查询首页热门服务列表
     *
     * @param regionId 区域id
     * @return 热门服务列表
     */
    @Override
    @Cacheable(value = RedisConstants.CacheName.HOT_SERVE, key = "#regionId", cacheManager = RedisConstants.CacheManager.FOREVER)
    public List<ServeAggregationSimpleResDTO> hotServes(Long regionId) {
        return serveMapper.findHotServesByRegionId(regionId);
    }

    /**
     * 根据区域id查询服务分类列表
     *
     * @param regionId 区域id
     * @return 服务分类列表
     */
    @Override
    @Cacheable(value = RedisConstants.CacheName.SERVE_TYPE, key = "#regionId", cacheManager = RedisConstants.CacheManager.FOREVER)
    public List<ServeAggregationTypeSimpleResDTO> getAllTypeByRegionId(Long regionId) {
        return serveMapper.queryServeTypeByRegionId(regionId);
    }

    /**
     * 根据服务id查询服务详情
     *
     * @param id 服务id
     * @return 服务详情
     */
    @Override
    public ServeAggregationSimpleResDTO getServeDetailById(Long id) {
        return serveMapper.getServeDetailById(id);
    }
}
