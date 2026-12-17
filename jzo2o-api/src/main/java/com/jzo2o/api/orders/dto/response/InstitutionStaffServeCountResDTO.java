package com.jzo2o.api.orders.dto.response;

public class InstitutionStaffServeCountResDTO {
   private Integer count;

   public Integer getCount() {
      return this.count;
   }

   public void setCount(final Integer count) {
      this.count = count;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof InstitutionStaffServeCountResDTO)) {
         return false;
      } else {
         InstitutionStaffServeCountResDTO other = (InstitutionStaffServeCountResDTO)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$count = this.getCount();
            Object other$count = other.getCount();
            if (this$count == null) {
               if (other$count != null) {
                  return false;
               }
            } else if (!this$count.equals(other$count)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof InstitutionStaffServeCountResDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $count = this.getCount();
      result = result * 59 + ($count == null ? 43 : $count.hashCode());
      return result;
   }

   public String toString() {
      return "InstitutionStaffServeCountResDTO(count=" + this.getCount() + ")";
   }

   public InstitutionStaffServeCountResDTO() {
   }

   public InstitutionStaffServeCountResDTO(final Integer count) {
      this.count = count;
   }
}
