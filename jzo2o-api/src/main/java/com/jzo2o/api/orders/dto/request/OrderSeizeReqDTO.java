package com.jzo2o.api.orders.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("抢单模型")
public class OrderSeizeReqDTO {
   @ApiModelProperty("抢单id")
   private Long seizeId;
   @ApiModelProperty("服务人员或机构id")
   private Long serveProviderId;
   @ApiModelProperty("服务人员或机构类型，2：服务人员，3：机构")
   private Integer serveProviderType;

   public Long getSeizeId() {
      return this.seizeId;
   }

   public Long getServeProviderId() {
      return this.serveProviderId;
   }

   public Integer getServeProviderType() {
      return this.serveProviderType;
   }

   public void setSeizeId(final Long seizeId) {
      this.seizeId = seizeId;
   }

   public void setServeProviderId(final Long serveProviderId) {
      this.serveProviderId = serveProviderId;
   }

   public void setServeProviderType(final Integer serveProviderType) {
      this.serveProviderType = serveProviderType;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof OrderSeizeReqDTO)) {
         return false;
      } else {
         OrderSeizeReqDTO other = (OrderSeizeReqDTO)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$seizeId = this.getSeizeId();
            Object other$seizeId = other.getSeizeId();
            if (this$seizeId == null) {
               if (other$seizeId != null) {
                  return false;
               }
            } else if (!this$seizeId.equals(other$seizeId)) {
               return false;
            }

            Object this$serveProviderId = this.getServeProviderId();
            Object other$serveProviderId = other.getServeProviderId();
            if (this$serveProviderId == null) {
               if (other$serveProviderId != null) {
                  return false;
               }
            } else if (!this$serveProviderId.equals(other$serveProviderId)) {
               return false;
            }

            Object this$serveProviderType = this.getServeProviderType();
            Object other$serveProviderType = other.getServeProviderType();
            if (this$serveProviderType == null) {
               if (other$serveProviderType != null) {
                  return false;
               }
            } else if (!this$serveProviderType.equals(other$serveProviderType)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof OrderSeizeReqDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $seizeId = this.getSeizeId();
      result = result * 59 + ($seizeId == null ? 43 : $seizeId.hashCode());
      Object $serveProviderId = this.getServeProviderId();
      result = result * 59 + ($serveProviderId == null ? 43 : $serveProviderId.hashCode());
      Object $serveProviderType = this.getServeProviderType();
      result = result * 59 + ($serveProviderType == null ? 43 : $serveProviderType.hashCode());
      return result;
   }

   public String toString() {
      Long var10000 = this.getSeizeId();
      return "OrderSeizeReqDTO(seizeId=" + var10000 + ", serveProviderId=" + this.getServeProviderId() + ", serveProviderType=" + this.getServeProviderType() + ")";
   }
}
