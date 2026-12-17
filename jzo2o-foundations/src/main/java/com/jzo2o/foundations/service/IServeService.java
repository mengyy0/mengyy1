package com.jzo2o.foundations.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jzo2o.api.foundations.dto.response.ServeAggregationResDTO;
import com.jzo2o.common.model.PageResult;
import com.jzo2o.foundations.model.domain.Serve;
import com.jzo2o.foundations.model.dto.request.ServePageQueryReqDTO;
import com.jzo2o.foundations.model.dto.request.ServeUpsertReqDTO;
import com.jzo2o.foundations.model.dto.response.ServeResDTO;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 区域服务 服务类
 * </p>
 *
 * @author itcast
 * @since 2023-07-03
 */
public interface IServeService extends IService<Serve> {

    /**
     * 区域服务批量新增
     *
     * @param serveUpsertReqDTOList 服务新增参数列表
     */
    void batchAdd(List<ServeUpsertReqDTO> serveUpsertReqDTOList);

    /**
     * 区域服务分页查询
     *
     * @param servePageQueryReqDTO 服务分页查询参数
     * @return 分页结果
     */
    PageResult<ServeResDTO> page(ServePageQueryReqDTO servePageQueryReqDTO);

    /**
     * 区域服务价格修改
     *
     * @param id    服务id
     * @param price 价格
     * @return 更新后的服务
     */
    Serve updatePrice(Long id, BigDecimal price);

    /**
     * 区域服务上架
     *
     * @param id 服务id
     * @return 更新后的服务
     */
    Serve onSale(Long id);

    /**
     * 区域服务下架
     *
     * @param id 服务id
     */
    void offSale(Long id);

    /**
     * 区域服务设置热门
     *
     * @param id 服务id
     */
    void onHot(Long id);

    /**
     * 区域服务取消热门
     *
     * @param id 服务id
     */
    void offHot(Long id);

    /**
     * 区域服务删除
     *
     * @param id 服务id
     */
    void deleteById(Long id);

    /**
     * 根据区域id和售卖状态统计服务数量
     *
     * @param regionId   区域id
     * @param saleStatus 售卖状态
     * @return 服务数量
     */
    int queryServeCountByRegionIdAndSaleStatus(Long regionId, Integer saleStatus);

    /**
     * 根据服务项id和售卖状态统计服务数量
     *
     * @param serveItemId 服务项id
     * @param saleStatus  售卖状态
     * @return 服务数量
     */
    int queryServeCountByServeItemIdAndSaleStatus(Long serveItemId, Integer saleStatus);

    /**
     * 查询区域服务信息并进行缓存
     * @param id 对应serve表的主键
     * @return 区域服务信息
     */
    Serve queryServeByIdCache(Long id);

    /**
     * 根据服务id查询服务聚合信息
     *
     * @param id 服务id
     * @return 服务聚合信息
     */
    ServeAggregationResDTO findById(Long id);

    void loadAllServeToEs() throws IOException;
}
