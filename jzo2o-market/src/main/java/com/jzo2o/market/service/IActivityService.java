package com.jzo2o.market.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jzo2o.common.model.PageResult;
import com.jzo2o.market.model.domain.Activity;
import com.jzo2o.market.model.dto.request.ActivityQueryForPageReqDTO;
import com.jzo2o.market.model.dto.request.ActivitySaveReqDTO;
import com.jzo2o.market.model.dto.response.ActivityInfoResDTO;
import com.jzo2o.market.model.dto.response.SeizeCouponInfoResDTO;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author itcast
 * @since 2023-09-16
 */
public interface IActivityService extends IService<Activity> {

    /**
     * 分页查询优惠券活动
     *
     * @param reqDTO 分页查询条件
     * @return 分页结果
     */
    PageResult<ActivityInfoResDTO> queryForPage(ActivityQueryForPageReqDTO reqDTO);

    /**
     * 根据活动id查询优惠券活动详情
     *
     * @param id 活动id
     * @return 活动详情
     */
    ActivityInfoResDTO queryById(Long id);

    /**
     * 保存优惠券活动，新增或修改共用
     *
     * @param reqDTO 活动信息
     */
    void save(ActivitySaveReqDTO reqDTO);

    /**
     * 撤销活动，活动作废并将该活动下未使用的优惠券置为已失效
     *
     * @param id 活动id
     */
    void revoke(Long id);

    /**
     * 活动状态变更：待生效到点改为进行中，到发放结束时间改为已失效
     */
    void updateStatus();

    /**
     * 用户端抢券列表查询，从缓存获取活动信息
     *
     * @param tabType 页面tab类型，1：疯抢中，2：即将开始
     * @return 抢券活动列表
     */
    List<SeizeCouponInfoResDTO> queryForListFromCache(Integer tabType);

    /**
     * 从缓存获取指定活动信息
     *
     * @param id 活动id
     * @return 活动信息，不存在返回null
     */
    Activity queryActivityFromCacheById(Long id);

    /**
     * 扣减活动库存，使用数据库乐观锁
     *
     * @param id  活动id
     * @param num 扣减数量
     * @return 影响行数，0表示库存不足
     */
    int updateActivityStock(Long id, Integer num);

    /**
     * 预热活动信息及库存到Redis
     */
    void preHeat();

}
