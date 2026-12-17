package com.jzo2o.api.market.dto.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@ApiModel("优惠券信息")
public class AvailableCouponsResDTO {
   @ApiModelProperty("优惠券id")
   private Long id;
   @ApiModelProperty(
      value = "活动名称",
      required = true
   )
   private String name;
   @ApiModelProperty(
      value = "活动id",
      required = true
   )
   private Long activityId;
   @ApiModelProperty(
      value = "使用类型，1：满减，2：折扣",
      required = true
   )
   private Integer type;
   @ApiModelProperty(
      value = "折扣",
      required = false
   )
   private Integer discountRate;
   @ApiModelProperty(
      value = "优惠金额",
      required = false
   )
   private BigDecimal discountAmount;
   @ApiModelProperty(
      value = "满减条件,0:表示无门槛",
      required = true
   )
   private BigDecimal amountCondition;
   @ApiModelProperty("优惠券过期时间")
   private LocalDateTime validityTime;

   public Long getId() {
      return this.id;
   }

   public String getName() {
      return this.name;
   }

   public Long getActivityId() {
      return this.activityId;
   }

   public Integer getType() {
      return this.type;
   }

   public Integer getDiscountRate() {
      return this.discountRate;
   }

   public BigDecimal getDiscountAmount() {
      return this.discountAmount;
   }

   public BigDecimal getAmountCondition() {
      return this.amountCondition;
   }

   public LocalDateTime getValidityTime() {
      return this.validityTime;
   }

   public void setId(final Long id) {
      this.id = id;
   }

   public void setName(final String name) {
      this.name = name;
   }

   public void setActivityId(final Long activityId) {
      this.activityId = activityId;
   }

   public void setType(final Integer type) {
      this.type = type;
   }

   public void setDiscountRate(final Integer discountRate) {
      this.discountRate = discountRate;
   }

   public void setDiscountAmount(final BigDecimal discountAmount) {
      this.discountAmount = discountAmount;
   }

   public void setAmountCondition(final BigDecimal amountCondition) {
      this.amountCondition = amountCondition;
   }

   public void setValidityTime(final LocalDateTime validityTime) {
      this.validityTime = validityTime;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof AvailableCouponsResDTO)) {
         return false;
      } else {
         AvailableCouponsResDTO other = (AvailableCouponsResDTO)o;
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

            Object this$activityId = this.getActivityId();
            Object other$activityId = other.getActivityId();
            if (this$activityId == null) {
               if (other$activityId != null) {
                  return false;
               }
            } else if (!this$activityId.equals(other$activityId)) {
               return false;
            }

            Object this$type = this.getType();
            Object other$type = other.getType();
            if (this$type == null) {
               if (other$type != null) {
                  return false;
               }
            } else if (!this$type.equals(other$type)) {
               return false;
            }

            Object this$discountRate = this.getDiscountRate();
            Object other$discountRate = other.getDiscountRate();
            if (this$discountRate == null) {
               if (other$discountRate != null) {
                  return false;
               }
            } else if (!this$discountRate.equals(other$discountRate)) {
               return false;
            }

            Object this$name = this.getName();
            Object other$name = other.getName();
            if (this$name == null) {
               if (other$name != null) {
                  return false;
               }
            } else if (!this$name.equals(other$name)) {
               return false;
            }

            Object this$discountAmount = this.getDiscountAmount();
            Object other$discountAmount = other.getDiscountAmount();
            if (this$discountAmount == null) {
               if (other$discountAmount != null) {
                  return false;
               }
            } else if (!this$discountAmount.equals(other$discountAmount)) {
               return false;
            }

            Object this$amountCondition = this.getAmountCondition();
            Object other$amountCondition = other.getAmountCondition();
            if (this$amountCondition == null) {
               if (other$amountCondition != null) {
                  return false;
               }
            } else if (!this$amountCondition.equals(other$amountCondition)) {
               return false;
            }

            Object this$validityTime = this.getValidityTime();
            Object other$validityTime = other.getValidityTime();
            if (this$validityTime == null) {
               if (other$validityTime != null) {
                  return false;
               }
            } else if (!this$validityTime.equals(other$validityTime)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof AvailableCouponsResDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $id = this.getId();
      result = result * 59 + ($id == null ? 43 : $id.hashCode());
      Object $activityId = this.getActivityId();
      result = result * 59 + ($activityId == null ? 43 : $activityId.hashCode());
      Object $type = this.getType();
      result = result * 59 + ($type == null ? 43 : $type.hashCode());
      Object $discountRate = this.getDiscountRate();
      result = result * 59 + ($discountRate == null ? 43 : $discountRate.hashCode());
      Object $name = this.getName();
      result = result * 59 + ($name == null ? 43 : $name.hashCode());
      Object $discountAmount = this.getDiscountAmount();
      result = result * 59 + ($discountAmount == null ? 43 : $discountAmount.hashCode());
      Object $amountCondition = this.getAmountCondition();
      result = result * 59 + ($amountCondition == null ? 43 : $amountCondition.hashCode());
      Object $validityTime = this.getValidityTime();
      result = result * 59 + ($validityTime == null ? 43 : $validityTime.hashCode());
      return result;
   }

   public String toString() {
      Long var10000 = this.getId();
      return "AvailableCouponsResDTO(id=" + var10000 + ", name=" + this.getName() + ", activityId=" + this.getActivityId() + ", type=" + this.getType() + ", discountRate=" + this.getDiscountRate() + ", discountAmount=" + String.valueOf(this.getDiscountAmount()) + ", amountCondition=" + String.valueOf(this.getAmountCondition()) + ", validityTime=" + String.valueOf(this.getValidityTime()) + ")";
   }
}
