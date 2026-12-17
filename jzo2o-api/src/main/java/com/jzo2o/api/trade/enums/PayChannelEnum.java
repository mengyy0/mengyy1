package com.jzo2o.api.trade.enums;

public enum PayChannelEnum {
   ALI_PAY(1, "支付宝"),
   WECHAT_PAY(2, "微信支付");

   private final Integer code;
   private final String value;

   private PayChannelEnum(Integer code, String value) {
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
   private static PayChannelEnum[] $values() {
      return new PayChannelEnum[]{ALI_PAY, WECHAT_PAY};
   }
}
