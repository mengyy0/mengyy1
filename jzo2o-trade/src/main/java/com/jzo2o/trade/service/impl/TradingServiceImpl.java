package com.jzo2o.trade.service.impl;

import cn.hutool.core.util.IdUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jzo2o.api.trade.dto.request.PayReqDTO;
import com.jzo2o.common.constants.MqConstants;
import com.jzo2o.common.expcetions.CommonException;
import com.jzo2o.common.model.msg.TradeStatusMsg;
import com.jzo2o.trade.enums.TradingStateEnum;
import com.jzo2o.trade.mapper.TradingMapper;
import com.jzo2o.trade.model.domain.Trading;
import com.jzo2o.trade.service.ITradingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 交易单服务实现
 *
 * @author bo.Li
 */
@Service
@Slf4j
public class TradingServiceImpl extends ServiceImpl<TradingMapper, Trading> implements ITradingService {

    @Autowired
    private TradingMapper tradingMapper;
    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Override
    public Trading addTrading(PayReqDTO payReqDTO) {
        // 根据业务订单号查询是否存在非交易关闭的记录
        LambdaQueryWrapper<Trading> queryWrapper = new LambdaQueryWrapper<Trading>()
                .eq(Trading::getProductOrderNo, payReqDTO.getProductOrderNo())
                .ne(Trading::getTradingState, TradingStateEnum.JYGB.getCode());
        Trading trading = tradingMapper.selectOne(queryWrapper);
        if (trading != null) {
            throw new CommonException("请勿重复支付");
        }
        trading = new Trading();
        trading.setTradingOrderNo(IdUtil.getSnowflake().nextId() + "");
        trading.setTradingAmount(payReqDTO.getTradingAmount());
        trading.setTradingChannel(payReqDTO.getTradingChannel().name());
        trading.setTradingType(payReqDTO.getPayType().name());
        trading.setTradingState(TradingStateEnum.FKZ.getCode());
        trading.setMemo(payReqDTO.getMemo());
        trading.setProductOrderNo(payReqDTO.getProductOrderNo());

        tradingMapper.insert(trading);

        return trading;
    }

    @Override
    public void paySuccess(String tradeId, String transactionId) {
        // 商户订单号即交易单id
        Trading trading = getById(Long.parseLong(tradeId));
        if (trading == null) {
            throw new CommonException("交易单不存在");
        }
        // 幂等处理：已付款直接返回
        if (TradingStateEnum.YFK.getCode().equals(trading.getTradingState())) {
            return;
        }
        // 更新交易单状态为已付款
        trading.setTradingState(TradingStateEnum.YFK.getCode());
        trading.setTradingStateDesc(TradingStateEnum.YFK.getValue());
        trading.setTransactionId(transactionId);
        updateById(trading);

        // 发送消息通知订单服务更新支付状态
        TradeStatusMsg tradeStatusMsg = TradeStatusMsg.builder()
                .tradingOrderNo(trading.getId())
                .productAppId("jzo2o.orders")
                .productOrderNo(trading.getProductOrderNo())
                .transactionId(transactionId)
                .tradingChannel(trading.getTradingChannel())
                .statusCode(TradingStateEnum.YFK.getCode())
                .statusName(TradingStateEnum.YFK.getValue())
                .created(System.currentTimeMillis())
                .build();
        rabbitTemplate.convertAndSend(MqConstants.Exchanges.TRADE,
                MqConstants.RoutingKeys.TRADE_UPDATE_STATUS,
                JSONUtil.toJsonStr(tradeStatusMsg));
    }
}
