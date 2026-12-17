package com.jzo2o.trade.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * 微信支付配置
 *
 * @author bo.Li
 */
@Configuration
@ConfigurationProperties(prefix = "wechat")
@Data
public class WechatProperties {

    /**
     * 小程序/公众号 AppID
     */
    private String appId;

    /**
     * 商户号
     */
    private String mchId;

    /**
     * 支付结果回调地址
     */
    private String notifyUrl;

    /**
     * 商户私钥
     */
    private String privateKey;

    /**
     * 商户证书序列号
     */
    private String merchantSerialNumber;

    /**
     * APIv3 密钥
     */
    private String apiV3Key;
}
