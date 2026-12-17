package com.jzo2o.trade.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jzo2o.api.trade.dto.request.PayReqDTO;
import com.jzo2o.trade.model.domain.Trading;

/**
 * 交易单服务
 *
 * @author bo.Li
 */
public interface ITradingService extends IService<Trading> {

    /**
     * 新增交易单
     *
     * @param payReqDTO 支付请求参数
     * @return 交易单
     */
    Trading addTrading(PayReqDTO payReqDTO);

    /**
     * 支付成功回调处理
     *
     * @param tradeId       商户订单号（交易单id）
     * @param transactionId 第三方交易号
     */
    void paySuccess(String tradeId, String transactionId);
}
