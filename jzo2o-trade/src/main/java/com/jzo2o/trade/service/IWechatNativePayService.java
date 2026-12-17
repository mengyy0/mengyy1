package com.jzo2o.trade.service;

import com.jzo2o.api.trade.dto.response.PayResDTO;
import com.jzo2o.trade.model.domain.Trading;

/**
 * 微信 native 支付服务
 *
 * @author bo.Li
 */
public interface IWechatNativePayService {

    /**
     * 微信 native 下单，生成支付二维码
     *
     * @param trading 交易单
     * @return 支付响应数据
     */
    PayResDTO pay(Trading trading);
}
