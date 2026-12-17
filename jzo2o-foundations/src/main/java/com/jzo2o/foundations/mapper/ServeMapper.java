package com.jzo2o.foundations.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jzo2o.api.foundations.dto.response.ServeAggregationResDTO;
import com.jzo2o.foundations.model.domain.Serve;
import com.jzo2o.foundations.model.domain.ServeSearch;
import com.jzo2o.foundations.model.dto.response.ServeAggregationSimpleResDTO;
import com.jzo2o.foundations.model.dto.response.ServeAggregationTypeSimpleResDTO;
import com.jzo2o.foundations.model.dto.response.ServeCategoryResDTO;
import com.jzo2o.foundations.model.dto.response.ServeResDTO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * Mapper 接口
 * </p>
 *
 * @author itcast
 * @since 2023-07-03
 */
public interface ServeMapper extends BaseMapper<Serve> {

    /**
     * 区域服务分页查询
     *
     * @param regionId 区域id
     * @return 区域服务列表
     */
    List<ServeResDTO> queryList(@Param("regionId") Long regionId);

    /**
     * 根据区域id查询首页服务分类及服务项列表
     *
     * @param regionId 区域id
     * @return 首页服务分类列表
     */
    List<ServeCategoryResDTO> findServeIconCategoryByRegionId(@Param("regionId") Long regionId);

    /**
     * 根据区域id查询首页热门服务列表
     *
     * @param regionId 区域id
     * @return 热门服务列表
     */
    List<ServeAggregationSimpleResDTO> findHotServesByRegionId(@Param("regionId") Long regionId);

    /**
     * 根据区域id查询服务分类列表
     *
     * @param regionId 区域id
     * @return 服务分类列表
     */
    List<ServeAggregationTypeSimpleResDTO> queryServeTypeByRegionId(@Param("regionId") Long regionId);

    /**
     * 根据服务id查询服务详情
     *
     * @param id 服务id
     * @return 服务详情
     */
    ServeAggregationSimpleResDTO getServeDetailById(@Param("id") Long id);

    List<ServeSearch> loadAllServes();

    /**
     * 根据服务id查询服务搜索信息
     *
     * @param id 服务id
     * @return 服务搜索信息
     */
    ServeSearch queryServeSearchById(@Param("id") Long id);

    /**
     * 根据服务id查询服务聚合信息
     *
     * @param id 服务id
     * @return 服务聚合信息
     */
    ServeAggregationResDTO queryServeAggregationById(@Param("id") Long id);
}
