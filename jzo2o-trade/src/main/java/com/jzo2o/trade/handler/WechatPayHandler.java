package com.jzo2o.trade.handler;

import com.jzo2o.api.trade.dto.response.PayResDTO;
import com.jzo2o.api.trade.enums.PayChannelEnum;
import com.jzo2o.api.trade.enums.PayTypeEnum;
import com.jzo2o.trade.model.domain.Trading;
import com.jzo2o.trade.service.IWechatNativePayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 微信支付策略实现
 *
 * @author bo.Li
 */
@Component
public class WechatPayHandler implements PayHandler {

    @Autowired
    private IWechatNativePayService wechatNativePayService;

    @Override
    public PayResDTO process(Trading trading) {
        PayResDTO resDTO = new PayResDTO();
        // 微信 native 支付方式
        if (PayTypeEnum.NATIVE.name().equals(trading.getTradingType())) {
            resDTO = wechatNativePayService.pay(trading);
        }
        // todo 后续微信其他支付方式
        return resDTO;
    }

    @Override
    public Integer getChannel() {
        return PayChannelEnum.WECHAT_PAY.getCode();
    }
}
