package com.jzo2o.api.trade.enums;

public enum PayTypeEnum {
   NATIVE(1, "NATIVE"),
   APP(2, "APP支付"),
   JSAPI(3, "JSAPI");

   private final Integer code;
   private final String value;

   private PayTypeEnum(Integer code, String value) {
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
   private static PayTypeEnum[] $values() {
      return new PayTypeEnum[]{NATIVE, APP, JSAPI};
   }
}
