package com.jzo2o.api.orders.dto.response;

public class ServeProviderIdResDTO {
   private Long serveProviderId;

   public Long getServeProviderId() {
      return this.serveProviderId;
   }

   public void setServeProviderId(final Long serveProviderId) {
      this.serveProviderId = serveProviderId;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ServeProviderIdResDTO)) {
         return false;
      } else {
         ServeProviderIdResDTO other = (ServeProviderIdResDTO)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$serveProviderId = this.getServeProviderId();
            Object other$serveProviderId = other.getServeProviderId();
            if (this$serveProviderId == null) {
               if (other$serveProviderId != null) {
                  return false;
               }
            } else if (!this$serveProviderId.equals(other$serveProviderId)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof ServeProviderIdResDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $serveProviderId = this.getServeProviderId();
      result = result * 59 + ($serveProviderId == null ? 43 : $serveProviderId.hashCode());
      return result;
   }

   public String toString() {
      return "ServeProviderIdResDTO(serveProviderId=" + this.getServeProviderId() + ")";
   }

   public ServeProviderIdResDTO() {
   }

   public ServeProviderIdResDTO(final Long serveProviderId) {
      this.serveProviderId = serveProviderId;
   }
}
