package com.jzo2o.orders.manager.task;

import com.jzo2o.orders.base.model.domain.Orders;
import com.jzo2o.orders.manager.service.IOrdersManagerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * 超时未支付订单自动取消定时任务
 *
 * @author bo.Li
 */
@Component
@Slf4j
public class OrderUnPayCancelTask {

    @Resource
    private IOrdersManagerService orderService;

    @Scheduled(cron = "0 0/1 * * * ?")
    public void checkPayStatus() {
        log.info("定时任务检查15分钟之前还是未支付订单...");
        List<Orders> unPayOrders = orderService.getUnPayOrders();
        if (CollectionUtils.isEmpty(unPayOrders)) {
            log.info("没有需要取消的订单");
            return;
        }
        for (Orders unPayOrder : unPayOrders) {
            orderService.orderCancel(unPayOrder.getId(), "超时未支付取消");
        }
    }
}
