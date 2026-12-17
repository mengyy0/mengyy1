package com.jzo2o.trade.handler;

import com.jzo2o.api.trade.dto.response.PayResDTO;
import com.jzo2o.trade.model.domain.Trading;

/**
 * 支付策略接口
 *
 * @author bo.Li
 */
public interface PayHandler {

    /**
     * 执行支付
     *
     * @param trading 交易单
     * @return 支付响应数据
     */
    PayResDTO process(Trading trading);

    /**
     * 获取支付渠道
     *
     * @return 支付渠道编码
     */
    Integer getChannel();
}
