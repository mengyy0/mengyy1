package com.jzo2o.api.publics.dto.response;

public class PhoneResDTO {
   private String phone;

   public String getPhone() {
      return this.phone;
   }

   public void setPhone(final String phone) {
      this.phone = phone;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof PhoneResDTO)) {
         return false;
      } else {
         PhoneResDTO other = (PhoneResDTO)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$phone = this.getPhone();
            Object other$phone = other.getPhone();
            if (this$phone == null) {
               if (other$phone != null) {
                  return false;
               }
            } else if (!this$phone.equals(other$phone)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof PhoneResDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $phone = this.getPhone();
      result = result * 59 + ($phone == null ? 43 : $phone.hashCode());
      return result;
   }

   public String toString() {
      return "PhoneResDTO(phone=" + this.getPhone() + ")";
   }

   public PhoneResDTO() {
   }

   public PhoneResDTO(final String phone) {
      this.phone = phone;
   }
}
