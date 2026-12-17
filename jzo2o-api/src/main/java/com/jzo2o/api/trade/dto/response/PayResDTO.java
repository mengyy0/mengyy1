package com.jzo2o.api.trade.dto.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("交易数据对象")
public class PayResDTO {
   @ApiModelProperty("主键")
   private Long id;
   @ApiModelProperty("统一下单返回信息")
   private String placeOrderMsg;
   @ApiModelProperty("二维码base64数据")
   private String qrCode;

   public static PayResDTOBuilder builder() {
      return new PayResDTOBuilder();
   }

   public Long getId() {
      return this.id;
   }

   public String getPlaceOrderMsg() {
      return this.placeOrderMsg;
   }

   public String getQrCode() {
      return this.qrCode;
   }

   public void setId(final Long id) {
      this.id = id;
   }

   public void setPlaceOrderMsg(final String placeOrderMsg) {
      this.placeOrderMsg = placeOrderMsg;
   }

   public void setQrCode(final String qrCode) {
      this.qrCode = qrCode;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof PayResDTO)) {
         return false;
      } else {
         PayResDTO other = (PayResDTO)o;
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

            Object this$placeOrderMsg = this.getPlaceOrderMsg();
            Object other$placeOrderMsg = other.getPlaceOrderMsg();
            if (this$placeOrderMsg == null) {
               if (other$placeOrderMsg != null) {
                  return false;
               }
            } else if (!this$placeOrderMsg.equals(other$placeOrderMsg)) {
               return false;
            }

            Object this$qrCode = this.getQrCode();
            Object other$qrCode = other.getQrCode();
            if (this$qrCode == null) {
               if (other$qrCode != null) {
                  return false;
               }
            } else if (!this$qrCode.equals(other$qrCode)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof PayResDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $id = this.getId();
      result = result * 59 + ($id == null ? 43 : $id.hashCode());
      Object $placeOrderMsg = this.getPlaceOrderMsg();
      result = result * 59 + ($placeOrderMsg == null ? 43 : $placeOrderMsg.hashCode());
      Object $qrCode = this.getQrCode();
      result = result * 59 + ($qrCode == null ? 43 : $qrCode.hashCode());
      return result;
   }

   public String toString() {
      Long var10000 = this.getId();
      return "PayResDTO(id=" + var10000 + ", placeOrderMsg=" + this.getPlaceOrderMsg() + ", qrCode=" + this.getQrCode() + ")";
   }

   public PayResDTO() {
   }

   public PayResDTO(final Long id, final String placeOrderMsg, final String qrCode) {
      this.id = id;
      this.placeOrderMsg = placeOrderMsg;
      this.qrCode = qrCode;
   }

   public static class PayResDTOBuilder {
      private Long id;
      private String placeOrderMsg;
      private String qrCode;

      PayResDTOBuilder() {
      }

      public PayResDTOBuilder id(final Long id) {
         this.id = id;
         return this;
      }

      public PayResDTOBuilder placeOrderMsg(final String placeOrderMsg) {
         this.placeOrderMsg = placeOrderMsg;
         return this;
      }

      public PayResDTOBuilder qrCode(final String qrCode) {
         this.qrCode = qrCode;
         return this;
      }

      public PayResDTO build() {
         return new PayResDTO(this.id, this.placeOrderMsg, this.qrCode);
      }

      public String toString() {
         return "PayResDTO.PayResDTOBuilder(id=" + this.id + ", placeOrderMsg=" + this.placeOrderMsg + ", qrCode=" + this.qrCode + ")";
      }
   }
}
