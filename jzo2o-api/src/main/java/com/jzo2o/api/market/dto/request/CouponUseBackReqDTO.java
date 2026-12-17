package com.jzo2o.api.market.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("优惠券使用退回请求模型")
public class CouponUseBackReqDTO {
   @ApiModelProperty("优惠券id")
   private Long id;
   @ApiModelProperty("订单id")
   private Long ordersId;
   @ApiModelProperty("用户id")
   private Long userId;

   public Long getId() {
      return this.id;
   }

   public Long getOrdersId() {
      return this.ordersId;
   }

   public Long getUserId() {
      return this.userId;
   }

   public void setId(final Long id) {
      this.id = id;
   }

   public void setOrdersId(final Long ordersId) {
      this.ordersId = ordersId;
   }

   public void setUserId(final Long userId) {
      this.userId = userId;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof CouponUseBackReqDTO)) {
         return false;
      } else {
         CouponUseBackReqDTO other = (CouponUseBackReqDTO)o;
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

            Object this$userId = this.getUserId();
            Object other$userId = other.getUserId();
            if (this$userId == null) {
               if (other$userId != null) {
                  return false;
               }
            } else if (!this$userId.equals(other$userId)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof CouponUseBackReqDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $id = this.getId();
      result = result * 59 + ($id == null ? 43 : $id.hashCode());
      Object $ordersId = this.getOrdersId();
      result = result * 59 + ($ordersId == null ? 43 : $ordersId.hashCode());
      Object $userId = this.getUserId();
      result = result * 59 + ($userId == null ? 43 : $userId.hashCode());
      return result;
   }

   public String toString() {
      Long var10000 = this.getId();
      return "CouponUseBackReqDTO(id=" + var10000 + ", ordersId=" + this.getOrdersId() + ", userId=" + this.getUserId() + ")";
   }
}
