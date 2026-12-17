package com.jzo2o.api.trade.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum TradingStateEnum {
   FKZ(2, "付款中"),
   FKSB(3, "付款失败"),
   YJS(4, "已结算（已付款）"),
   QXDD(5, "取消订单"),
   MD(6, "免单"),
   GZ(7, "挂账");

   @JsonValue
   private final Integer code;
   private final String value;

   private TradingStateEnum(Integer code, String value) {
      this.code = code;
      this.value = value;
   }

   public Integer getCode() {
      return this.code;
   }

   public String getValue() {
      return this.value;
   }

   // $FF: synthetic method
   private static TradingStateEnum[] $values() {
      return new TradingStateEnum[]{FKZ, FKSB, YJS, QXDD, MD, GZ};
   }
}
