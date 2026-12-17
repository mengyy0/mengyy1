package com.jzo2o.api.market.dto.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.math.BigDecimal;

@ApiModel("优惠券使用返回信息模型")
public class CouponUseResDTO {
   @ApiModelProperty("优惠金额")
   private BigDecimal discountAmount;

   public BigDecimal getDiscountAmount() {
      return this.discountAmount;
   }

   public void setDiscountAmount(final BigDecimal discountAmount) {
      this.discountAmount = discountAmount;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof CouponUseResDTO)) {
         return false;
      } else {
         CouponUseResDTO other = (CouponUseResDTO)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$discountAmount = this.getDiscountAmount();
            Object other$discountAmount = other.getDiscountAmount();
            if (this$discountAmount == null) {
               if (other$discountAmount != null) {
                  return false;
               }
            } else if (!this$discountAmount.equals(other$discountAmount)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof CouponUseResDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $discountAmount = this.getDiscountAmount();
      result = result * 59 + ($discountAmount == null ? 43 : $discountAmount.hashCode());
      return result;
   }

   public String toString() {
      return "CouponUseResDTO(discountAmount=" + String.valueOf(this.getDiscountAmount()) + ")";
   }
}
