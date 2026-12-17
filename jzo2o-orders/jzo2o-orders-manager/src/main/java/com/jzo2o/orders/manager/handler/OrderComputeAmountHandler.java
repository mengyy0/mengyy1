package com.jzo2o.orders.manager.handler;

import com.jzo2o.orders.base.model.domain.Orders;
import com.jzo2o.orders.manager.model.dto.request.PlaceOrderReqDTO;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;

/**
 * 订单金额计算处理器
 *
 * @author bo.Li
 */
@Slf4j
public class OrderComputeAmountHandler extends OrderHandler {

    @Override
    public void process(Orders orders, PlaceOrderReqDTO orderReqDTO) {
        log.info("计算订单金额");
        // 根据优惠券ID获取优惠券信息
        // 计算订单金额
        BigDecimal totalAmount = orders.getPrice().multiply(new BigDecimal(orders.getPurNum()));
        orders.setTotalAmount(totalAmount);
        orders.setDiscountAmount(new BigDecimal(0));
        orders.setRealPayAmount(totalAmount);

        handler.process(orders, orderReqDTO);
    }
}
