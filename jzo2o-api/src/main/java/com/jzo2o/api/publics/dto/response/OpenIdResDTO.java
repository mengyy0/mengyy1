package com.jzo2o.api.publics.dto.response;

public class OpenIdResDTO {
   private String openId;

   public String getOpenId() {
      return this.openId;
   }

   public void setOpenId(final String openId) {
      this.openId = openId;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof OpenIdResDTO)) {
         return false;
      } else {
         OpenIdResDTO other = (OpenIdResDTO)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$openId = this.getOpenId();
            Object other$openId = other.getOpenId();
            if (this$openId == null) {
               if (other$openId != null) {
                  return false;
               }
            } else if (!this$openId.equals(other$openId)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof OpenIdResDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $openId = this.getOpenId();
      result = result * 59 + ($openId == null ? 43 : $openId.hashCode());
      return result;
   }

   public String toString() {
      return "OpenIdResDTO(openId=" + this.getOpenId() + ")";
   }

   public OpenIdResDTO() {
   }

   public OpenIdResDTO(final String openId) {
      this.openId = openId;
   }
}
