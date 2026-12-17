package com.jzo2o.market.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jzo2o.common.model.PageResult;
import com.jzo2o.market.model.domain.Coupon;
import com.jzo2o.market.model.dto.request.CouponOperationPageQueryReqDTO;
import com.jzo2o.market.model.dto.request.SeizeCouponReqDTO;
import com.jzo2o.market.model.dto.response.CouponInfoResDTO;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author itcast
 * @since 2023-09-16
 */
public interface ICouponService extends IService<Coupon> {

    /**
     * 运营端分页查询优惠券领取记录
     *
     * @param reqDTO 查询条件
     * @return 分页结果
     */
    PageResult<CouponInfoResDTO> queryForPageOfOperation(CouponOperationPageQueryReqDTO reqDTO);

    /**
     * 查询用户的优惠券列表，按优惠券id游标分页
     *
     * @param lastId 上一页最后一张优惠券id，为空查询第一页
     * @param userId 用户id
     * @param status 优惠券状态，1：未使用，2：已使用，3：已失效
     * @return 优惠券列表
     */
    List<CouponInfoResDTO> queryForList(Long lastId, Long userId, Integer status);

    /**
     * 已领取的优惠券到期未使用自动置为已失效
     */
    void processExpireCoupon();

    /**
     * 用户抢券
     *
     * @param reqDTO 抢券请求
     */
    void seizeCoupon(SeizeCouponReqDTO reqDTO);

}
