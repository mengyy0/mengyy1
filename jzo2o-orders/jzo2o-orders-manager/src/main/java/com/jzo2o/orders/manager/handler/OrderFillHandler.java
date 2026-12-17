package com.jzo2o.orders.manager.handler;

import cn.hutool.core.util.RandomUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.jzo2o.api.customer.AddressBookApi;
import com.jzo2o.api.customer.dto.response.AddressBookResDTO;
import com.jzo2o.api.foundations.ServeApi;
import com.jzo2o.api.foundations.dto.response.ServeAggregationResDTO;
import com.jzo2o.mvc.utils.UserContext;
import com.jzo2o.orders.base.enums.OrderPayStatusEnum;
import com.jzo2o.orders.base.enums.OrderStatusEnum;
import com.jzo2o.orders.base.model.domain.Orders;
import com.jzo2o.orders.manager.model.dto.request.PlaceOrderReqDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.data.redis.core.RedisTemplate;

import java.time.LocalDate;

/**
 * 订单数据填充处理器
 *
 * @author bo.Li
 */
@Slf4j
public class OrderFillHandler extends OrderHandler {

    private AddressBookApi bookApi;
    private ServeApi serveApi;
    private RedisTemplate redisTemplate;

    private final static String KEY_PREFIX = "ORDERNO:";
    private final static String ORDER_NO = "%s%08d%02d%03d%02d";

    public OrderFillHandler() {
        this.bookApi = SpringUtil.getBean(AddressBookApi.class);
        this.serveApi = SpringUtil.getBean(ServeApi.class);
        redisTemplate = SpringUtil.getBean(RedisTemplate.class);
    }

    /**
     * 生成订单id 格式：2位年+8位序号+2位月+3位随机数+2位日
     *
     * @return 订单id
     */
    private Long generateOrderId() {
        LocalDate now = LocalDate.now();
        String key = KEY_PREFIX + now.getYear() + now.getMonthValue();
        // 通过Redis自增序列得到序号
        Long id = redisTemplate.opsForValue().increment(key, 1);
        // 截取年的后两位
        String year = now.getYear() + "";

        String format = String.format(ORDER_NO, year.substring(2), id, now.getMonthValue(), RandomUtil.randomInt(1000), now.getDayOfMonth());
        return Long.parseLong(format);
    }

    @Override
    public void process(Orders orders, PlaceOrderReqDTO orderReqDTO) {
        log.info("填充订单数据");
        AddressBookResDTO address = bookApi.getAddressById(orderReqDTO.getAddressBookId());
        if (address == null) {
            throw new RuntimeException("地址错误");
        }
        ServeAggregationResDTO serve = serveApi.findById(orderReqDTO.getServeId());
        if (serve == null || serve.getSaleStatus() == 1) {
            throw new RuntimeException("服务下架");
        }

        // 开始填充订单数据
        orders.setUserId(UserContext.currentUserId());
        BeanUtils.copyProperties(serve, orders);
        orders.setServeId(serve.getId());
        // 这里有个天坑，设置订单编号的时候一定要放在上面个BeanUtils.copyProperties()后面，否则订单编号会被覆盖
        orders.setId(generateOrderId());

        orders.setOrdersStatus(OrderStatusEnum.NO_PAY.getStatus());
        orders.setPayStatus(OrderPayStatusEnum.NO_PAY.getStatus());
        orders.setPurNum(orderReqDTO.getPurNum());

        // 地址信息设置
        orders.setServeAddress(address.getAddress());
        orders.setContactsPhone(address.getPhone());
        orders.setContactsName(address.getName());
        // 服务时间
        orders.setServeStartTime(orderReqDTO.getServeStartTime());

        handler.process(orders, orderReqDTO);
    }
}
