package com.jzo2o.market.controller.consumer;

import com.jzo2o.market.model.dto.request.SeizeCouponReqDTO;
import com.jzo2o.market.model.dto.response.CouponInfoResDTO;
import com.jzo2o.market.service.ICouponService;
import com.jzo2o.mvc.utils.UserContext;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 用户端-优惠券相关接口
 *
 * @author itcast
 */
@Validated
@RestController("consumerCouponController")
@RequestMapping("/consumer/coupon")
@Api(tags = "用户端-优惠券相关接口")
public class ConsumerCouponController {

    @Resource
    private ICouponService couponService;

    @GetMapping("/my")
    @ApiOperation("我的优惠券列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "status", value = "优惠券状态，1:未使用，2:已使用，3:已失效", required = true, dataTypeClass = Integer.class),
            @ApiImplicitParam(name = "lastId", value = "上一次查询最后一张优惠券id", required = false, dataTypeClass = Long.class)
    })
    public List<CouponInfoResDTO> queryMyCoupon(@RequestParam("status") Integer status,
                                                @RequestParam(value = "lastId", required = false) Long lastId) {
        return couponService.queryForList(lastId, UserContext.currentUserId(), status);
    }

    @PostMapping("/seize")
    @ApiOperation("抢券接口")
    public void seizeCoupon(@Validated @RequestBody SeizeCouponReqDTO reqDTO) {
        couponService.seizeCoupon(reqDTO);
    }

}
