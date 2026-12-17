package com.jzo2o.api.foundations.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("服务项简略响应值")
public class ServeItemSimpleDTO {
   @ApiModelProperty("主键")
   private Long serveItemId;
   @ApiModelProperty("服务名称")
   private String serveItemName;

   public Long getServeItemId() {
      return this.serveItemId;
   }

   public String getServeItemName() {
      return this.serveItemName;
   }

   public void setServeItemId(final Long serveItemId) {
      this.serveItemId = serveItemId;
   }

   public void setServeItemName(final String serveItemName) {
      this.serveItemName = serveItemName;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ServeItemSimpleDTO)) {
         return false;
      } else {
         ServeItemSimpleDTO other = (ServeItemSimpleDTO)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$serveItemId = this.getServeItemId();
            Object other$serveItemId = other.getServeItemId();
            if (this$serveItemId == null) {
               if (other$serveItemId != null) {
                  return false;
               }
            } else if (!this$serveItemId.equals(other$serveItemId)) {
               return false;
            }

            Object this$serveItemName = this.getServeItemName();
            Object other$serveItemName = other.getServeItemName();
            if (this$serveItemName == null) {
               if (other$serveItemName != null) {
                  return false;
               }
            } else if (!this$serveItemName.equals(other$serveItemName)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof ServeItemSimpleDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $serveItemId = this.getServeItemId();
      result = result * 59 + ($serveItemId == null ? 43 : $serveItemId.hashCode());
      Object $serveItemName = this.getServeItemName();
      result = result * 59 + ($serveItemName == null ? 43 : $serveItemName.hashCode());
      return result;
   }

   public String toString() {
      Long var10000 = this.getServeItemId();
      return "ServeItemSimpleDTO(serveItemId=" + var10000 + ", serveItemName=" + this.getServeItemName() + ")";
   }
}
