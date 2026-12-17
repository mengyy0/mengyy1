package com.jzo2o.orders.manager.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jzo2o.api.trade.TradingApi;
import com.jzo2o.api.trade.dto.request.PayReqDTO;
import com.jzo2o.api.trade.dto.response.PayResDTO;
import com.jzo2o.api.trade.enums.PayTypeEnum;
import com.jzo2o.common.expcetions.CommonException;
import com.jzo2o.mvc.utils.UserContext;
import com.jzo2o.orders.base.enums.OrderPayStatusEnum;
import com.jzo2o.orders.base.mapper.OrdersMapper;
import com.jzo2o.orders.base.model.domain.Orders;
import com.jzo2o.orders.manager.handler.OrderComputeAmountHandler;
import com.jzo2o.orders.manager.handler.OrderFillHandler;
import com.jzo2o.orders.manager.handler.OrderParamCheckHandler;
import com.jzo2o.orders.manager.handler.OrderSaveDbHandler;
import com.jzo2o.orders.manager.model.dto.request.OrdersPayReqDTO;
import com.jzo2o.orders.manager.model.dto.request.PlaceOrderReqDTO;
import com.jzo2o.orders.manager.model.dto.response.PlaceOrderResDTO;
import com.jzo2o.orders.manager.service.IOrdersCreateService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

/**
 * <p>
 * 下单服务类
 * </p>
 *
 * @author itcast
 * @since 2023-07-10
 */
@Slf4j
@Service
public class OrdersCreateServiceImpl extends ServiceImpl<OrdersMapper, Orders> implements IOrdersCreateService {

    /**
     * 重复下单锁有效期，单位秒
     */
    private static final long PLACE_ORDER_LOCK_TTL = 20;

    @Resource
    private RedisTemplate redisTemplate;

    @Resource
    private TradingApi tradingApi;

    @Override
    public PlaceOrderResDTO placeOrder(PlaceOrderReqDTO orderReqDTO) {
        Long userId = UserContext.currentUserId();
        // 下单信息指纹：服务、地址、预约时间、数量都相同才视为重复下单
        String orderFingerprint = orderReqDTO.getServeId() + ":" + orderReqDTO.getAddressBookId()
                + ":" + orderReqDTO.getServeStartTime() + ":" + orderReqDTO.getPurNum();
        String key = "PLACE-ORDER:" + userId + ":" + orderFingerprint;
        Boolean flag = redisTemplate.opsForValue().setIfAbsent(key, "1", PLACE_ORDER_LOCK_TTL, TimeUnit.SECONDS);
        if (!Boolean.TRUE.equals(flag)) {
            throw new CommonException("请勿重复下单");
        }

        try {
            // 基本数据校验
            // 订单基础数据填充
            // 算价（优惠券相关处理）
            // 落库
            // 后续操作
            OrderParamCheckHandler orderParamCheckHandler = new OrderParamCheckHandler();
            OrderFillHandler orderFillHandler = new OrderFillHandler();
            OrderComputeAmountHandler orderComputeAmountHandler = new OrderComputeAmountHandler();
            OrderSaveDbHandler orderSaveDbHandler = new OrderSaveDbHandler();
            // 任务编排
            orderParamCheckHandler.setNext(orderFillHandler);
            orderFillHandler.setNext(orderComputeAmountHandler);
            orderComputeAmountHandler.setNext(orderSaveDbHandler);

            Orders orders = new Orders();
            orderParamCheckHandler.process(orders, orderReqDTO);

            return new PlaceOrderResDTO(orders.getId());
        } catch (RuntimeException e) {
            // 下单失败释放锁，允许用户立即重试
            redisTemplate.delete(key);
            throw e;
        }
    }

    @Override
    public PayResDTO toPay(OrdersPayReqDTO ordersPayReqDTO, Long id) {
        PayReqDTO payReqDTO = new PayReqDTO();

        Orders orders = getById(id);
        if (orders == null) {
            throw new CommonException("订单号不存在");
        }
        if (orders.getPayStatus() == OrderPayStatusEnum.PAY_SUCCESS.getStatus()) {
            throw new CommonException("订单已支付");
        }
        payReqDTO.setPayType(PayTypeEnum.NATIVE);
        payReqDTO.setProductOrderNo(id);
        payReqDTO.setTradingAmount(orders.getTotalAmount());
        payReqDTO.setMemo(orders.getServeItemName());
        payReqDTO.setTradingChannel(ordersPayReqDTO.getTradingChannel());

        PayResDTO resDTO = tradingApi.toPay(payReqDTO);
        // 更新数据库交易单号
        orders.setTradingOrderNo(resDTO.getId());
        updateById(orders);
        return resDTO;
    }

}
