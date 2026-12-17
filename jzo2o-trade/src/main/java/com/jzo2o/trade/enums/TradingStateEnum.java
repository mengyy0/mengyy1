package com.jzo2o.trade.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 交易单状态枚举
 *
 * @author zzj
 * @version 1.0
 */
public enum TradingStateEnum{

    FKZ(1, "付款中"),
    YFK(2, "已付款"),
    JYGB(3, "交易关闭");

    @EnumValue
    @JsonValue
    private final Integer code;
    private final String value;

    TradingStateEnum(Integer code, String value) {
        this.code = code;
        this.value = value;
    }

    public Integer getCode() {
        return this.code;
    }

    public String getValue() {
        return this.value;
    }
}
