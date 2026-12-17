package com.jzo2o.trade.service.impl;

import cn.hutool.extra.spring.SpringUtil;
import com.jzo2o.api.trade.dto.request.PayReqDTO;
import com.jzo2o.api.trade.dto.response.PayResDTO;
import com.jzo2o.common.expcetions.CommonException;
import com.jzo2o.trade.handler.PayHandler;
import com.jzo2o.trade.model.domain.Trading;
import com.jzo2o.trade.service.IPayService;
import com.jzo2o.trade.service.ITradingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

/**
 * 支付服务实现，采用策略模式适配多种支付方式（微信、支付宝等）
 *
 * @author bo.Li
 */
@Service
@Slf4j
public class PayServiceImpl implements IPayService {

    @Autowired
    private ITradingService tradingService;

    /**
     * 支付渠道 -> 支付处理器
     */
    public final static Map<Integer, PayHandler> payHandlerMap = new HashMap<>();

    @PostConstruct
    public void initPayMap() {
        log.info("初始化支付类型和实现map");
        Map<String, PayHandler> beansOfType = SpringUtil.getBeansOfType(PayHandler.class);
        PayHandler payHandler = null;
        for (Map.Entry<String, PayHandler> entry : beansOfType.entrySet()) {
            payHandler = entry.getValue();
            payHandlerMap.put(payHandler.getChannel(), payHandler);
        }
        log.info("初始化结果：{}", payHandlerMap);
    }

    @Override
    public PayResDTO pay(PayReqDTO reqDTO) {
        PayResDTO resDTO = new PayResDTO();
        // 记录支付流水表
        Trading trading = tradingService.addTrading(reqDTO);
        // 根据支付渠道调用不同的支付方式
        PayHandler payHandler = payHandlerMap.get(reqDTO.getTradingChannel().getCode());
        if (payHandler == null) {
            throw new CommonException("不支持该支付方式");
        }
        resDTO = payHandler.process(trading);
        // 回填交易单主键，供订单服务记录交易单号
        resDTO.setId(trading.getId());
        // 回填交易流水表
        tradingService.updateById(trading);

        return resDTO;
    }
}
