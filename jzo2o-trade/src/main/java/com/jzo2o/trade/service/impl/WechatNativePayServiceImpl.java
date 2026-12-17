package com.jzo2o.trade.service.impl;

import cn.hutool.extra.qrcode.QrCodeUtil;
import cn.hutool.extra.qrcode.QrConfig;
import com.jzo2o.api.trade.dto.response.PayResDTO;
import com.jzo2o.trade.config.WechatProperties;
import com.jzo2o.trade.model.domain.Trading;
import com.jzo2o.trade.service.IWechatNativePayService;
import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.service.payments.nativepay.NativePayService;
import com.wechat.pay.java.service.payments.nativepay.model.Amount;
import com.wechat.pay.java.service.payments.nativepay.model.PrepayRequest;
import com.wechat.pay.java.service.payments.nativepay.model.PrepayResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * 微信 native 支付服务实现
 *
 * @author bo.Li
 */
@Service
@Slf4j
public class WechatNativePayServiceImpl implements IWechatNativePayService {

    @Autowired
    @Lazy
    private Config config;
    @Autowired
    private WechatProperties wechatProperties;

    @Override
    public PayResDTO pay(Trading trading) {
        NativePayService nativePayService = new NativePayService.Builder().config(config).build();
        // 构造请求参数
        PrepayRequest prepayRequest = new PrepayRequest();
        Amount amount = new Amount();
        // 微信单位为分，需要 *100
        amount.setTotal(trading.getTradingAmount().multiply(new BigDecimal(100)).intValue());
        prepayRequest.setAmount(amount);
        prepayRequest.setAppid(wechatProperties.getAppId());
        prepayRequest.setMchid(wechatProperties.getMchId());
        prepayRequest.setDescription(trading.getMemo());
        prepayRequest.setNotifyUrl(wechatProperties.getNotifyUrl());
        prepayRequest.setOutTradeNo(trading.getId() + "");

        PrepayResponse response = nativePayService.prepay(prepayRequest);

        // 构造返回结果
        PayResDTO resDTO = new PayResDTO();
        resDTO.setPlaceOrderMsg(response.getCodeUrl());
        String base64QrCode = QrCodeUtil.generateAsBase64(response.getCodeUrl(), new QrConfig(300, 300), "png");
        resDTO.setQrCode(base64QrCode);
        // 设置 trading 信息
        trading.setPlaceOrderMsg(response.getCodeUrl());
        trading.setQrCode(base64QrCode);

        return resDTO;
    }
}
