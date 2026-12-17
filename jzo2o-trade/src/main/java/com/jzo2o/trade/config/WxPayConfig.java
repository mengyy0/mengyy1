package com.jzo2o.trade.config;

import com.wechat.pay.java.core.RSAAutoCertificateConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

/**
 * 微信支付客户端配置
 *
 * @author bo.Li
 */
@Configuration
public class WxPayConfig {

    @Autowired
    private WechatProperties properties;

    /**
     * 返回具体类型 RSAAutoCertificateConfig，使其同时可作为 Config 与 NotificationConfig 注入
     * 使用懒加载，避免启动时因证书问题联网初始化失败导致服务无法启动
     */
    @Bean
    @Lazy
    public RSAAutoCertificateConfig config() {
        return new RSAAutoCertificateConfig.Builder()
                .merchantId(properties.getMchId())
                .privateKey(properties.getPrivateKey())
                .merchantSerialNumber(properties.getMerchantSerialNumber())
                .apiV3Key(properties.getApiV3Key())
                .build();
    }
}
