package com.jzo2o.orders.manager.handler;

import cn.hutool.extra.spring.SpringUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.jzo2o.common.expcetions.CommonException;
import com.jzo2o.orders.base.enums.OrderStatusEnum;
import com.jzo2o.orders.base.mapper.OrdersMapper;
import com.jzo2o.orders.base.model.domain.Orders;
import com.jzo2o.orders.manager.model.dto.request.PlaceOrderReqDTO;
import lombok.extern.slf4j.Slf4j;

/**
 * 订单落库处理器
 *
 * @author bo.Li
 */
@Slf4j
public class OrderSaveDbHandler extends OrderHandler {

    private OrdersMapper ordersMapper;

    public OrderSaveDbHandler() {
        this.ordersMapper = SpringUtil.getBean(OrdersMapper.class);
    }

    @Override
    public void process(Orders orders, PlaceOrderReqDTO orderReqDTO) {
        // 下单信息相同且已存在待支付订单，不允许重复下单
        if (existsSameUnPaidOrder(orders)) {
            throw new CommonException("请勿重复下单");
        }
        log.info("保存订单数据");
        ordersMapper.insert(orders);
    }

    /**
     * 是否存在下单信息完全相同的待支付订单
     *
     * @param orders 待保存订单
     * @return true：已存在相同的待支付订单
     */
    private boolean existsSameUnPaidOrder(Orders orders) {
        QueryWrapper<Orders> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", orders.getUserId())
                .eq("serve_id", orders.getServeId())
                .eq("serve_start_time", orders.getServeStartTime())
                .eq("pur_num", orders.getPurNum())
                .eq("serve_address", orders.getServeAddress())
                .eq("contacts_name", orders.getContactsName())
                .eq("contacts_phone", orders.getContactsPhone())
                .eq("orders_status", OrderStatusEnum.NO_PAY.getStatus());
        return ordersMapper.selectCount(wrapper) > 0;
    }
}
