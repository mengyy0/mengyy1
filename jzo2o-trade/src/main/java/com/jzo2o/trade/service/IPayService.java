package com.jzo2o.trade.service;

import com.jzo2o.api.trade.dto.request.PayReqDTO;
import com.jzo2o.api.trade.dto.response.PayResDTO;

/**
 * 支付服务
 *
 * @author bo.Li
 */
public interface IPayService {

    /**
     * 发起支付，生成支付二维码
     *
     * @param reqDTO 支付请求参数
     * @return 支付响应数据
     */
    PayResDTO pay(PayReqDTO reqDTO);
}
