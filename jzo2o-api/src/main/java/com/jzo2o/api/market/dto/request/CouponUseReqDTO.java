package com.jzo2o.api.market.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.math.BigDecimal;

@ApiModel("优惠券使用模型")
public class CouponUseReqDTO {
   @ApiModelProperty("优惠券id")
   private Long id;
   @ApiModelProperty("订单id")
   private Long ordersId;
   @ApiModelProperty("总金额")
   private BigDecimal totalAmount;

   public Long getId() {
      return this.id;
   }

   public Long getOrdersId() {
      return this.ordersId;
   }

   public BigDecimal getTotalAmount() {
      return this.totalAmount;
   }

   public void setId(final Long id) {
      this.id = id;
   }

   public void setOrdersId(final Long ordersId) {
      this.ordersId = ordersId;
   }

   public void setTotalAmount(final BigDecimal totalAmount) {
      this.totalAmount = totalAmount;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof CouponUseReqDTO)) {
         return false;
      } else {
         CouponUseReqDTO other = (CouponUseReqDTO)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$id = this.getId();
            Object other$id = other.getId();
            if (this$id == null) {
               if (other$id != null) {
                  return false;
               }
            } else if (!this$id.equals(other$id)) {
               return false;
            }

            Object this$ordersId = this.getOrdersId();
            Object other$ordersId = other.getOrdersId();
            if (this$ordersId == null) {
               if (other$ordersId != null) {
                  return false;
               }
            } else if (!this$ordersId.equals(other$ordersId)) {
               return false;
            }

            Object this$totalAmount = this.getTotalAmount();
            Object other$totalAmount = other.getTotalAmount();
            if (this$totalAmount == null) {
               if (other$totalAmount != null) {
                  return false;
               }
            } else if (!this$totalAmount.equals(other$totalAmount)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof CouponUseReqDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $id = this.getId();
      result = result * 59 + ($id == null ? 43 : $id.hashCode());
      Object $ordersId = this.getOrdersId();
      result = result * 59 + ($ordersId == null ? 43 : $ordersId.hashCode());
      Object $totalAmount = this.getTotalAmount();
      result = result * 59 + ($totalAmount == null ? 43 : $totalAmount.hashCode());
      return result;
   }

   public String toString() {
      Long var10000 = this.getId();
      return "CouponUseReqDTO(id=" + var10000 + ", ordersId=" + this.getOrdersId() + ", totalAmount=" + String.valueOf(this.getTotalAmount()) + ")";
   }
}
