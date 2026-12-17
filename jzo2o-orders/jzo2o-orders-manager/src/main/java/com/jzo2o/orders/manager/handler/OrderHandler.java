package com.jzo2o.orders.manager.handler;

import com.jzo2o.orders.base.model.domain.Orders;
import com.jzo2o.orders.manager.model.dto.request.PlaceOrderReqDTO;

/**
 * 订单处理抽象类，使用责任链模式串联下单的各个步骤
 *
 * @author bo.Li
 */
public abstract class OrderHandler {

    protected OrderHandler handler;

    public void setNext(OrderHandler orderHandler) {
        this.handler = orderHandler;
    }

    public abstract void process(Orders orders, PlaceOrderReqDTO orderReqDTO);
}
