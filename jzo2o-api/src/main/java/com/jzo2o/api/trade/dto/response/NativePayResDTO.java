package com.jzo2o.api.trade.dto.response;

import io.swagger.annotations.ApiModelProperty;

public class NativePayResDTO {
   @ApiModelProperty("二维码base64数据")
   private String qrCode;
   @ApiModelProperty("业务系统订单号")
   private Long productOrderNo;
   @ApiModelProperty("交易系统订单号【对于三方来说：商户订单】")
   private Long tradingOrderNo;
   @ApiModelProperty("支付渠道【支付宝、微信、现金、免单挂账】")
   private String tradingChannel;

   public String getQrCode() {
      return this.qrCode;
   }

   public Long getProductOrderNo() {
      return this.productOrderNo;
   }

   public Long getTradingOrderNo() {
      return this.tradingOrderNo;
   }

   public String getTradingChannel() {
      return this.tradingChannel;
   }

   public void setQrCode(final String qrCode) {
      this.qrCode = qrCode;
   }

   public void setProductOrderNo(final Long productOrderNo) {
      this.productOrderNo = productOrderNo;
   }

   public void setTradingOrderNo(final Long tradingOrderNo) {
      this.tradingOrderNo = tradingOrderNo;
   }

   public void setTradingChannel(final String tradingChannel) {
      this.tradingChannel = tradingChannel;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof NativePayResDTO)) {
         return false;
      } else {
         NativePayResDTO other = (NativePayResDTO)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$productOrderNo = this.getProductOrderNo();
            Object other$productOrderNo = other.getProductOrderNo();
            if (this$productOrderNo == null) {
               if (other$productOrderNo != null) {
                  return false;
               }
            } else if (!this$productOrderNo.equals(other$productOrderNo)) {
               return false;
            }

            Object this$tradingOrderNo = this.getTradingOrderNo();
            Object other$tradingOrderNo = other.getTradingOrderNo();
            if (this$tradingOrderNo == null) {
               if (other$tradingOrderNo != null) {
                  return false;
               }
            } else if (!this$tradingOrderNo.equals(other$tradingOrderNo)) {
               return false;
            }

            Object this$qrCode = this.getQrCode();
            Object other$qrCode = other.getQrCode();
            if (this$qrCode == null) {
               if (other$qrCode != null) {
                  return false;
               }
            } else if (!this$qrCode.equals(other$qrCode)) {
               return false;
            }

            Object this$tradingChannel = this.getTradingChannel();
            Object other$tradingChannel = other.getTradingChannel();
            if (this$tradingChannel == null) {
               if (other$tradingChannel != null) {
                  return false;
               }
            } else if (!this$tradingChannel.equals(other$tradingChannel)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof NativePayResDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $productOrderNo = this.getProductOrderNo();
      result = result * 59 + ($productOrderNo == null ? 43 : $productOrderNo.hashCode());
      Object $tradingOrderNo = this.getTradingOrderNo();
      result = result * 59 + ($tradingOrderNo == null ? 43 : $tradingOrderNo.hashCode());
      Object $qrCode = this.getQrCode();
      result = result * 59 + ($qrCode == null ? 43 : $qrCode.hashCode());
      Object $tradingChannel = this.getTradingChannel();
      result = result * 59 + ($tradingChannel == null ? 43 : $tradingChannel.hashCode());
      return result;
   }

   public String toString() {
      String var10000 = this.getQrCode();
      return "NativePayResDTO(qrCode=" + var10000 + ", productOrderNo=" + this.getProductOrderNo() + ", tradingOrderNo=" + this.getTradingOrderNo() + ", tradingChannel=" + this.getTradingChannel() + ")";
   }
}
