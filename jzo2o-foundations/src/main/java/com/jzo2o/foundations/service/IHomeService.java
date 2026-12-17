package com.jzo2o.foundations.service;

import com.jzo2o.foundations.model.dto.response.ServeAggregationSimpleResDTO;
import com.jzo2o.foundations.model.dto.response.ServeAggregationTypeSimpleResDTO;
import com.jzo2o.foundations.model.dto.response.ServeCategoryResDTO;

import java.util.List;

/**
 * <p>
 * 门户首页信息查询 服务类
 * </p>
 *
 * @author itcast
 */
public interface IHomeService {

    /**
     * 根据区域id查询首页服务分类及服务项（最多2个分类，每类最多4个服务项）
     *
     * @param regionId 区域id
     * @return 首页服务分类列表
     */
    List<ServeCategoryResDTO> getCategoryByRegionId(Long regionId);

    /**
     * 根据区域id查询首页热门服务列表
     *
     * @param regionId 区域id
     * @return 热门服务列表
     */
    List<ServeAggregationSimpleResDTO> hotServes(Long regionId);

    /**
     * 根据区域id查询服务分类列表
     *
     * @param regionId 区域id
     * @return 服务分类列表
     */
    List<ServeAggregationTypeSimpleResDTO> getAllTypeByRegionId(Long regionId);

    /**
     * 根据服务id查询服务详情
     *
     * @param id 服务id
     * @return 服务详情
     */
    ServeAggregationSimpleResDTO getServeDetailById(Long id);
}
