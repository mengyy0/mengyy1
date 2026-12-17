package com.jzo2o.api.trade.dto.request;

import com.jzo2o.api.trade.enums.PayChannelEnum;
import com.jzo2o.api.trade.enums.PayTypeEnum;
import io.swagger.annotations.ApiModelProperty;
import java.math.BigDecimal;

public class PayReqDTO {
   @ApiModelProperty(
      value = "业务系统订单号",
      required = true
   )
   private Long productOrderNo;
   @ApiModelProperty(
      value = "支付渠道",
      required = true
   )
   private PayChannelEnum tradingChannel;
   @ApiModelProperty(
      value = "支付类型(native、APP、小程序等)",
      required = true
   )
   private PayTypeEnum payType;
   @ApiModelProperty(
      value = "交易金额，单位：元",
      required = true
   )
   private BigDecimal tradingAmount;
   @ApiModelProperty(
      value = "备注，如：运费",
      required = true
   )
   private String memo;

   public Long getProductOrderNo() {
      return this.productOrderNo;
   }

   public PayChannelEnum getTradingChannel() {
      return this.tradingChannel;
   }

   public PayTypeEnum getPayType() {
      return this.payType;
   }

   public BigDecimal getTradingAmount() {
      return this.tradingAmount;
   }

   public String getMemo() {
      return this.memo;
   }

   public void setProductOrderNo(final Long productOrderNo) {
      this.productOrderNo = productOrderNo;
   }

   public void setTradingChannel(final PayChannelEnum tradingChannel) {
      this.tradingChannel = tradingChannel;
   }

   public void setPayType(final PayTypeEnum payType) {
      this.payType = payType;
   }

   public void setTradingAmount(final BigDecimal tradingAmount) {
      this.tradingAmount = tradingAmount;
   }

   public void setMemo(final String memo) {
      this.memo = memo;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof PayReqDTO)) {
         return false;
      } else {
         PayReqDTO other = (PayReqDTO)o;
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

            Object this$tradingChannel = this.getTradingChannel();
            Object other$tradingChannel = other.getTradingChannel();
            if (this$tradingChannel == null) {
               if (other$tradingChannel != null) {
                  return false;
               }
            } else if (!this$tradingChannel.equals(other$tradingChannel)) {
               return false;
            }

            Object this$payType = this.getPayType();
            Object other$payType = other.getPayType();
            if (this$payType == null) {
               if (other$payType != null) {
                  return false;
               }
            } else if (!this$payType.equals(other$payType)) {
               return false;
            }

            Object this$tradingAmount = this.getTradingAmount();
            Object other$tradingAmount = other.getTradingAmount();
            if (this$tradingAmount == null) {
               if (other$tradingAmount != null) {
                  return false;
               }
            } else if (!this$tradingAmount.equals(other$tradingAmount)) {
               return false;
            }

            Object this$memo = this.getMemo();
            Object other$memo = other.getMemo();
            if (this$memo == null) {
               if (other$memo != null) {
                  return false;
               }
            } else if (!this$memo.equals(other$memo)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof PayReqDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $productOrderNo = this.getProductOrderNo();
      result = result * 59 + ($productOrderNo == null ? 43 : $productOrderNo.hashCode());
      Object $tradingChannel = this.getTradingChannel();
      result = result * 59 + ($tradingChannel == null ? 43 : $tradingChannel.hashCode());
      Object $payType = this.getPayType();
      result = result * 59 + ($payType == null ? 43 : $payType.hashCode());
      Object $tradingAmount = this.getTradingAmount();
      result = result * 59 + ($tradingAmount == null ? 43 : $tradingAmount.hashCode());
      Object $memo = this.getMemo();
      result = result * 59 + ($memo == null ? 43 : $memo.hashCode());
      return result;
   }

   public String toString() {
      Long var10000 = this.getProductOrderNo();
      return "PayReqDTO(productOrderNo=" + var10000 + ", tradingChannel=" + String.valueOf(this.getTradingChannel()) + ", payType=" + String.valueOf(this.getPayType()) + ", tradingAmount=" + String.valueOf(this.getTradingAmount()) + ", memo=" + this.getMemo() + ")";
   }
}
