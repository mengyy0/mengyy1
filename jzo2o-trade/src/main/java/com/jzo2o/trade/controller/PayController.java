package com.jzo2o.trade.controller;

import com.jzo2o.api.trade.dto.request.PayReqDTO;
import com.jzo2o.api.trade.dto.response.PayResDTO;
import com.jzo2o.trade.service.IPayService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * 支付接口
 *
 * @author bo.Li
 */
@RestController
@Api(tags = "支付接口")
public class PayController {

    @Autowired
    private IPayService payService;

    /**
     * 服务与服务之间调用一定要加路径inner，因为在公共返回封装类中做了判断，
     * 如果请求路径中包含inner就不会帮我们生成公共返回部分数据，只返回我们指定的返回对象。
     */
    @PostMapping("/inner/pay")
    @ApiOperation(value = "支付")
    public PayResDTO pay(@RequestBody PayReqDTO reqDTO) {
        return payService.pay(reqDTO);
    }
}
