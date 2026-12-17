package com.jzo2o.orders.manager.listener;

import com.jzo2o.common.constants.MqConstants;
import com.jzo2o.orders.base.enums.OrderPayStatusEnum;
import com.jzo2o.orders.base.model.domain.Orders;
import com.jzo2o.orders.manager.service.IOrdersManagerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.LocalDateTime;

/**
 * 订单支付检查监听器，消费延迟消息判断订单是否已支付
 *
 * @author bo.Li
 */
@Component
@Slf4j
public class OrderPayCheckListener {

    @Resource
    private IOrdersManagerService orderService;

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = MqConstants.Queues.CHECK_PAY),
            exchange = @Exchange(name = MqConstants.Exchanges.CHECK_PAY),
            key = MqConstants.RoutingKeys.CHECK_PAY
    ))
    public void paySuccess(String message) {
        log.info("收到订单延迟消息:{}，检查订单是否支付", message);
        Orders orders = orderService.getById(Long.parseLong(message));
        if (orders == null) {
            log.info("订单居然不存在");
            return;
        }
        // 未满15分钟不处理，防止延迟消息未生效被立即消费导致误取消
        if (orders.getCreateTime() != null && orders.getCreateTime().plusMinutes(15).isAfter(LocalDateTime.now())) {
            return;
        }
        // 检查订单支付状态
        if (orders.getPayStatus() == OrderPayStatusEnum.NO_PAY.getStatus()) {
            orderService.orderCancel(orders.getId(), "超时未支付取消");
        }
    }
}
