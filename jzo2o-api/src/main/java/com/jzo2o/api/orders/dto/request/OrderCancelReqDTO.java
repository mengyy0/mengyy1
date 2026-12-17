package com.jzo2o.api.orders.dto.request;

public class OrderCancelReqDTO {
   private Long id;
   private String cancelReason;

   public Long getId() {
      return this.id;
   }

   public String getCancelReason() {
      return this.cancelReason;
   }

   public void setId(final Long id) {
      this.id = id;
   }

   public void setCancelReason(final String cancelReason) {
      this.cancelReason = cancelReason;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof OrderCancelReqDTO)) {
         return false;
      } else {
         OrderCancelReqDTO other = (OrderCancelReqDTO)o;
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

            Object this$cancelReason = this.getCancelReason();
            Object other$cancelReason = other.getCancelReason();
            if (this$cancelReason == null) {
               if (other$cancelReason != null) {
                  return false;
               }
            } else if (!this$cancelReason.equals(other$cancelReason)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof OrderCancelReqDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $id = this.getId();
      result = result * 59 + ($id == null ? 43 : $id.hashCode());
      Object $cancelReason = this.getCancelReason();
      result = result * 59 + ($cancelReason == null ? 43 : $cancelReason.hashCode());
      return result;
   }

   public String toString() {
      Long var10000 = this.getId();
      return "OrderCancelReqDTO(id=" + var10000 + ", cancelReason=" + this.getCancelReason() + ")";
   }
}
