package com.jzo2o.api.publics.dto.response;

public class LocationResDTO {
   private String location;

   public String getLocation() {
      return this.location;
   }

   public void setLocation(final String location) {
      this.location = location;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof LocationResDTO)) {
         return false;
      } else {
         LocationResDTO other = (LocationResDTO)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$location = this.getLocation();
            Object other$location = other.getLocation();
            if (this$location == null) {
               if (other$location != null) {
                  return false;
               }
            } else if (!this$location.equals(other$location)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof LocationResDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $location = this.getLocation();
      result = result * 59 + ($location == null ? 43 : $location.hashCode());
      return result;
   }

   public String toString() {
      return "LocationResDTO(location=" + this.getLocation() + ")";
   }

   public LocationResDTO() {
   }

   public LocationResDTO(final String location) {
      this.location = location;
   }
}
