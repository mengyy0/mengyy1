package com.jzo2o.api.trade.dto.response;

import io.swagger.annotations.ApiModelProperty;

public class ExecutionResultResDTO {
   @ApiModelProperty("退款单号")
   private Long refundNo;
   @ApiModelProperty("第三方支付的退款单号")
   private String refundId;
   @ApiModelProperty("退款状态 0:发起退款 1：退款中，2：退款成功，3：退款失败")
   private Integer refundStatus;

   public Long getRefundNo() {
      return this.refundNo;
   }

   public String getRefundId() {
      return this.refundId;
   }

   public Integer getRefundStatus() {
      return this.refundStatus;
   }

   public void setRefundNo(final Long refundNo) {
      this.refundNo = refundNo;
   }

   public void setRefundId(final String refundId) {
      this.refundId = refundId;
   }

   public void setRefundStatus(final Integer refundStatus) {
      this.refundStatus = refundStatus;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ExecutionResultResDTO)) {
         return false;
      } else {
         ExecutionResultResDTO other = (ExecutionResultResDTO)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$refundNo = this.getRefundNo();
            Object other$refundNo = other.getRefundNo();
            if (this$refundNo == null) {
               if (other$refundNo != null) {
                  return false;
               }
            } else if (!this$refundNo.equals(other$refundNo)) {
               return false;
            }

            Object this$refundStatus = this.getRefundStatus();
            Object other$refundStatus = other.getRefundStatus();
            if (this$refundStatus == null) {
               if (other$refundStatus != null) {
                  return false;
               }
            } else if (!this$refundStatus.equals(other$refundStatus)) {
               return false;
            }

            Object this$refundId = this.getRefundId();
            Object other$refundId = other.getRefundId();
            if (this$refundId == null) {
               if (other$refundId != null) {
                  return false;
               }
            } else if (!this$refundId.equals(other$refundId)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof ExecutionResultResDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $refundNo = this.getRefundNo();
      result = result * 59 + ($refundNo == null ? 43 : $refundNo.hashCode());
      Object $refundStatus = this.getRefundStatus();
      result = result * 59 + ($refundStatus == null ? 43 : $refundStatus.hashCode());
      Object $refundId = this.getRefundId();
      result = result * 59 + ($refundId == null ? 43 : $refundId.hashCode());
      return result;
   }

   public String toString() {
      Long var10000 = this.getRefundNo();
      return "ExecutionResultResDTO(refundNo=" + var10000 + ", refundId=" + this.getRefundId() + ", refundStatus=" + this.getRefundStatus() + ")";
   }

   public ExecutionResultResDTO() {
   }

   public ExecutionResultResDTO(final Long refundNo, final String refundId, final Integer refundStatus) {
      this.refundNo = refundNo;
      this.refundId = refundId;
      this.refundStatus = refundStatus;
   }
}
