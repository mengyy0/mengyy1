package com.jzo2o.orders.manager.handler;

import com.jzo2o.orders.base.model.domain.Orders;
import com.jzo2o.orders.manager.model.dto.request.PlaceOrderReqDTO;
import lombok.extern.slf4j.Slf4j;

/**
 * 订单参数校验处理器
 *
 * @author bo.Li
 */
@Slf4j
public class OrderParamCheckHandler extends OrderHandler {

    @Override
    public void process(Orders orders, PlaceOrderReqDTO orderReqDTO) {
        log.info("校验订单参数：{}", orderReqDTO);
        if (orderReqDTO.getPurNum() == null) {
            throw new RuntimeException("购买数量不能为空");
        }
        handler.process(orders, orderReqDTO);
    }
}
