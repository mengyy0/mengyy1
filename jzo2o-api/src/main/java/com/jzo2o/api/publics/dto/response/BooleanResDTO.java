package com.jzo2o.api.publics.dto.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("布尔值响应")
public class BooleanResDTO {
   @ApiModelProperty("是否成功")
   private Boolean isSuccess = false;

   public Boolean getIsSuccess() {
      return this.isSuccess;
   }

   public void setIsSuccess(final Boolean isSuccess) {
      this.isSuccess = isSuccess;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof BooleanResDTO)) {
         return false;
      } else {
         BooleanResDTO other = (BooleanResDTO)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$isSuccess = this.getIsSuccess();
            Object other$isSuccess = other.getIsSuccess();
            if (this$isSuccess == null) {
               if (other$isSuccess != null) {
                  return false;
               }
            } else if (!this$isSuccess.equals(other$isSuccess)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof BooleanResDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $isSuccess = this.getIsSuccess();
      result = result * 59 + ($isSuccess == null ? 43 : $isSuccess.hashCode());
      return result;
   }

   public String toString() {
      return "BooleanResDTO(isSuccess=" + this.getIsSuccess() + ")";
   }

   public BooleanResDTO() {
   }

   public BooleanResDTO(final Boolean isSuccess) {
      this.isSuccess = isSuccess;
   }
}
