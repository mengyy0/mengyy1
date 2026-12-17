package com.jzo2o.market.handler;

import com.jzo2o.market.service.IActivityService;
import com.jzo2o.market.service.ICouponService;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Slf4j
@Component
public class XxlJobHandler {

    @Resource
    private IActivityService activityService;

    @Resource
    private ICouponService couponService;

    /**
     * 活动状态修改，
     * 1.活动进行中状态修改
     * 2.活动已失效状态修改
     * 1分钟一次
     */
    @XxlJob("updateActivityStatus")
    public void updateActivitySatus() {
        log.info("定时修改活动状态...");
        try {
            activityService.updateStatus();
        } catch (Exception e) {
            log.error("定时修改活动状态异常", e);
        }
    }

    /**
     * 已领取优惠券自动过期任务
     */
    @XxlJob("processExpireCoupon")
    public void processExpireCoupon() {
        log.info("已领取优惠券自动过期任务开始...");
        try {
            couponService.processExpireCoupon();
        } catch (Exception e) {
            log.error("已领取优惠券自动过期任务异常", e);
        }
    }

    /**
     * 优惠券活动预热任务，将可抢活动信息及库存写入Redis缓存
     * 1分钟一次
     */
    @XxlJob("activityPreHeat")
    public void activityPreHeat() {
        log.info("优惠券活动预热任务开始...");
        try {
            activityService.preHeat();
        } catch (Exception e) {
            log.error("优惠券活动预热任务异常", e);
        }
    }

}
