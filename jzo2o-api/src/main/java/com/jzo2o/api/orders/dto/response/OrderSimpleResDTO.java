package com.jzo2o.api.orders.dto.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@ApiModel("订单简略响应数据")
public class OrderSimpleResDTO {
   @ApiModelProperty("订单id")
   private Long id;
   @ApiModelProperty("订单编码")
   private String ordersCode;
   @ApiModelProperty("服务项id")
   private Long serveItemId;
   @ApiModelProperty("服务项名称")
   private String serveItemName;
   @ApiModelProperty("服务项图片")
   private String serveItemImg;
   @ApiModelProperty("服务id")
   private Long serveId;
   @ApiModelProperty("订单状态，0：待支付，100：派单中，200：待服务，300：服务中，400：待评价，500：订单完成，600：订单取消，700：已关闭")
   private Integer ordersStatus;
   @ApiModelProperty("支付状态，0：待支付，1：支付成功")
   private Integer payStatus;
   @ApiModelProperty("退款状态，0：发起退款，1：退款中，2：退款成功  3：退款失败")
   private Integer refundStatus;
   @ApiModelProperty("评价状态，0：待评价，1：已评价")
   private Integer evaluationStatus;
   @ApiModelProperty("单价")
   private BigDecimal price;
   @ApiModelProperty("购买数量")
   private Integer purNum;
   @ApiModelProperty("订单总金额")
   private BigDecimal totalAmount;
   @ApiModelProperty("实际支付金额")
   private BigDecimal realPayAmount;
   @ApiModelProperty("服务详细地址")
   private String serveAddress;
   @ApiModelProperty("联系人手机号")
   private String contactsPhone;
   @ApiModelProperty("联系人姓名")
   private String contactsName;
   @ApiModelProperty("服务开始时间")
   private LocalDateTime serveStartTime;
   @ApiModelProperty("服务结束时间")
   private LocalDateTime serveEndTime;
   @ApiModelProperty("排序字段（serve_start_time秒级时间戳+订单id后6位）")
   private Long sortBy;
   @ApiModelProperty("创建时间")
   private LocalDateTime createTime;
   @ApiModelProperty("更新时间")
   private LocalDateTime updateTime;

   public Long getId() {
      return this.id;
   }

   public String getOrdersCode() {
      return this.ordersCode;
   }

   public Long getServeItemId() {
      return this.serveItemId;
   }

   public String getServeItemName() {
      return this.serveItemName;
   }

   public String getServeItemImg() {
      return this.serveItemImg;
   }

   public Long getServeId() {
      return this.serveId;
   }

   public Integer getOrdersStatus() {
      return this.ordersStatus;
   }

   public Integer getPayStatus() {
      return this.payStatus;
   }

   public Integer getRefundStatus() {
      return this.refundStatus;
   }

   public Integer getEvaluationStatus() {
      return this.evaluationStatus;
   }

   public BigDecimal getPrice() {
      return this.price;
   }

   public Integer getPurNum() {
      return this.purNum;
   }

   public BigDecimal getTotalAmount() {
      return this.totalAmount;
   }

   public BigDecimal getRealPayAmount() {
      return this.realPayAmount;
   }

   public String getServeAddress() {
      return this.serveAddress;
   }

   public String getContactsPhone() {
      return this.contactsPhone;
   }

   public String getContactsName() {
      return this.contactsName;
   }

   public LocalDateTime getServeStartTime() {
      return this.serveStartTime;
   }

   public LocalDateTime getServeEndTime() {
      return this.serveEndTime;
   }

   public Long getSortBy() {
      return this.sortBy;
   }

   public LocalDateTime getCreateTime() {
      return this.createTime;
   }

   public LocalDateTime getUpdateTime() {
      return this.updateTime;
   }

   public void setId(final Long id) {
      this.id = id;
   }

   public void setOrdersCode(final String ordersCode) {
      this.ordersCode = ordersCode;
   }

   public void setServeItemId(final Long serveItemId) {
      this.serveItemId = serveItemId;
   }

   public void setServeItemName(final String serveItemName) {
      this.serveItemName = serveItemName;
   }

   public void setServeItemImg(final String serveItemImg) {
      this.serveItemImg = serveItemImg;
   }

   public void setServeId(final Long serveId) {
      this.serveId = serveId;
   }

   public void setOrdersStatus(final Integer ordersStatus) {
      this.ordersStatus = ordersStatus;
   }

   public void setPayStatus(final Integer payStatus) {
      this.payStatus = payStatus;
   }

   public void setRefundStatus(final Integer refundStatus) {
      this.refundStatus = refundStatus;
   }

   public void setEvaluationStatus(final Integer evaluationStatus) {
      this.evaluationStatus = evaluationStatus;
   }

   public void setPrice(final BigDecimal price) {
      this.price = price;
   }

   public void setPurNum(final Integer purNum) {
      this.purNum = purNum;
   }

   public void setTotalAmount(final BigDecimal totalAmount) {
      this.totalAmount = totalAmount;
   }

   public void setRealPayAmount(final BigDecimal realPayAmount) {
      this.realPayAmount = realPayAmount;
   }

   public void setServeAddress(final String serveAddress) {
      this.serveAddress = serveAddress;
   }

   public void setContactsPhone(final String contactsPhone) {
      this.contactsPhone = contactsPhone;
   }

   public void setContactsName(final String contactsName) {
      this.contactsName = contactsName;
   }

   public void setServeStartTime(final LocalDateTime serveStartTime) {
      this.serveStartTime = serveStartTime;
   }

   public void setServeEndTime(final LocalDateTime serveEndTime) {
      this.serveEndTime = serveEndTime;
   }

   public void setSortBy(final Long sortBy) {
      this.sortBy = sortBy;
   }

   public void setCreateTime(final LocalDateTime createTime) {
      this.createTime = createTime;
   }

   public void setUpdateTime(final LocalDateTime updateTime) {
      this.updateTime = updateTime;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof OrderSimpleResDTO)) {
         return false;
      } else {
         OrderSimpleResDTO other = (OrderSimpleResDTO)o;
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

            Object this$serveItemId = this.getServeItemId();
            Object other$serveItemId = other.getServeItemId();
            if (this$serveItemId == null) {
               if (other$serveItemId != null) {
                  return false;
               }
            } else if (!this$serveItemId.equals(other$serveItemId)) {
               return false;
            }

            Object this$serveId = this.getServeId();
            Object other$serveId = other.getServeId();
            if (this$serveId == null) {
               if (other$serveId != null) {
                  return false;
               }
            } else if (!this$serveId.equals(other$serveId)) {
               return false;
            }

            Object this$ordersStatus = this.getOrdersStatus();
            Object other$ordersStatus = other.getOrdersStatus();
            if (this$ordersStatus == null) {
               if (other$ordersStatus != null) {
                  return false;
               }
            } else if (!this$ordersStatus.equals(other$ordersStatus)) {
               return false;
            }

            Object this$payStatus = this.getPayStatus();
            Object other$payStatus = other.getPayStatus();
            if (this$payStatus == null) {
               if (other$payStatus != null) {
                  return false;
               }
            } else if (!this$payStatus.equals(other$payStatus)) {
               return false;
            }

            Object this$refundStatus = this.getRefundStatus();
            Object other$refundStatus = other.getRefundStatus();
            if (this$refundStatus == null) {
               if (other$refundStatus != null) {
                  return false;
               }
            } else if (!this$refundStatus.equals(other$refundStatus)) {
               return false;
            }

            Object this$evaluationStatus = this.getEvaluationStatus();
            Object other$evaluationStatus = other.getEvaluationStatus();
            if (this$evaluationStatus == null) {
               if (other$evaluationStatus != null) {
                  return false;
               }
            } else if (!this$evaluationStatus.equals(other$evaluationStatus)) {
               return false;
            }

            Object this$purNum = this.getPurNum();
            Object other$purNum = other.getPurNum();
            if (this$purNum == null) {
               if (other$purNum != null) {
                  return false;
               }
            } else if (!this$purNum.equals(other$purNum)) {
               return false;
            }

            Object this$sortBy = this.getSortBy();
            Object other$sortBy = other.getSortBy();
            if (this$sortBy == null) {
               if (other$sortBy != null) {
                  return false;
               }
            } else if (!this$sortBy.equals(other$sortBy)) {
               return false;
            }

            Object this$ordersCode = this.getOrdersCode();
            Object other$ordersCode = other.getOrdersCode();
            if (this$ordersCode == null) {
               if (other$ordersCode != null) {
                  return false;
               }
            } else if (!this$ordersCode.equals(other$ordersCode)) {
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

            Object this$serveItemImg = this.getServeItemImg();
            Object other$serveItemImg = other.getServeItemImg();
            if (this$serveItemImg == null) {
               if (other$serveItemImg != null) {
                  return false;
               }
            } else if (!this$serveItemImg.equals(other$serveItemImg)) {
               return false;
            }

            Object this$price = this.getPrice();
            Object other$price = other.getPrice();
            if (this$price == null) {
               if (other$price != null) {
                  return false;
               }
            } else if (!this$price.equals(other$price)) {
               return false;
            }

            Object this$totalAmount = this.getTotalAmount();
            Object other$totalAmount = other.getTotalAmount();
            if (this$totalAmount == null) {
               if (other$totalAmount != null) {
                  return false;
               }
            } else if (!this$totalAmount.equals(other$totalAmount)) {
               return false;
            }

            Object this$realPayAmount = this.getRealPayAmount();
            Object other$realPayAmount = other.getRealPayAmount();
            if (this$realPayAmount == null) {
               if (other$realPayAmount != null) {
                  return false;
               }
            } else if (!this$realPayAmount.equals(other$realPayAmount)) {
               return false;
            }

            Object this$serveAddress = this.getServeAddress();
            Object other$serveAddress = other.getServeAddress();
            if (this$serveAddress == null) {
               if (other$serveAddress != null) {
                  return false;
               }
            } else if (!this$serveAddress.equals(other$serveAddress)) {
               return false;
            }

            Object this$contactsPhone = this.getContactsPhone();
            Object other$contactsPhone = other.getContactsPhone();
            if (this$contactsPhone == null) {
               if (other$contactsPhone != null) {
                  return false;
               }
            } else if (!this$contactsPhone.equals(other$contactsPhone)) {
               return false;
            }

            Object this$contactsName = this.getContactsName();
            Object other$contactsName = other.getContactsName();
            if (this$contactsName == null) {
               if (other$contactsName != null) {
                  return false;
               }
            } else if (!this$contactsName.equals(other$contactsName)) {
               return false;
            }

            Object this$serveStartTime = this.getServeStartTime();
            Object other$serveStartTime = other.getServeStartTime();
            if (this$serveStartTime == null) {
               if (other$serveStartTime != null) {
                  return false;
               }
            } else if (!this$serveStartTime.equals(other$serveStartTime)) {
               return false;
            }

            Object this$serveEndTime = this.getServeEndTime();
            Object other$serveEndTime = other.getServeEndTime();
            if (this$serveEndTime == null) {
               if (other$serveEndTime != null) {
                  return false;
               }
            } else if (!this$serveEndTime.equals(other$serveEndTime)) {
               return false;
            }

            Object this$createTime = this.getCreateTime();
            Object other$createTime = other.getCreateTime();
            if (this$createTime == null) {
               if (other$createTime != null) {
                  return false;
               }
            } else if (!this$createTime.equals(other$createTime)) {
               return false;
            }

            Object this$updateTime = this.getUpdateTime();
            Object other$updateTime = other.getUpdateTime();
            if (this$updateTime == null) {
               if (other$updateTime != null) {
                  return false;
               }
            } else if (!this$updateTime.equals(other$updateTime)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof OrderSimpleResDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $id = this.getId();
      result = result * 59 + ($id == null ? 43 : $id.hashCode());
      Object $serveItemId = this.getServeItemId();
      result = result * 59 + ($serveItemId == null ? 43 : $serveItemId.hashCode());
      Object $serveId = this.getServeId();
      result = result * 59 + ($serveId == null ? 43 : $serveId.hashCode());
      Object $ordersStatus = this.getOrdersStatus();
      result = result * 59 + ($ordersStatus == null ? 43 : $ordersStatus.hashCode());
      Object $payStatus = this.getPayStatus();
      result = result * 59 + ($payStatus == null ? 43 : $payStatus.hashCode());
      Object $refundStatus = this.getRefundStatus();
      result = result * 59 + ($refundStatus == null ? 43 : $refundStatus.hashCode());
      Object $evaluationStatus = this.getEvaluationStatus();
      result = result * 59 + ($evaluationStatus == null ? 43 : $evaluationStatus.hashCode());
      Object $purNum = this.getPurNum();
      result = result * 59 + ($purNum == null ? 43 : $purNum.hashCode());
      Object $sortBy = this.getSortBy();
      result = result * 59 + ($sortBy == null ? 43 : $sortBy.hashCode());
      Object $ordersCode = this.getOrdersCode();
      result = result * 59 + ($ordersCode == null ? 43 : $ordersCode.hashCode());
      Object $serveItemName = this.getServeItemName();
      result = result * 59 + ($serveItemName == null ? 43 : $serveItemName.hashCode());
      Object $serveItemImg = this.getServeItemImg();
      result = result * 59 + ($serveItemImg == null ? 43 : $serveItemImg.hashCode());
      Object $price = this.getPrice();
      result = result * 59 + ($price == null ? 43 : $price.hashCode());
      Object $totalAmount = this.getTotalAmount();
      result = result * 59 + ($totalAmount == null ? 43 : $totalAmount.hashCode());
      Object $realPayAmount = this.getRealPayAmount();
      result = result * 59 + ($realPayAmount == null ? 43 : $realPayAmount.hashCode());
      Object $serveAddress = this.getServeAddress();
      result = result * 59 + ($serveAddress == null ? 43 : $serveAddress.hashCode());
      Object $contactsPhone = this.getContactsPhone();
      result = result * 59 + ($contactsPhone == null ? 43 : $contactsPhone.hashCode());
      Object $contactsName = this.getContactsName();
      result = result * 59 + ($contactsName == null ? 43 : $contactsName.hashCode());
      Object $serveStartTime = this.getServeStartTime();
      result = result * 59 + ($serveStartTime == null ? 43 : $serveStartTime.hashCode());
      Object $serveEndTime = this.getServeEndTime();
      result = result * 59 + ($serveEndTime == null ? 43 : $serveEndTime.hashCode());
      Object $createTime = this.getCreateTime();
      result = result * 59 + ($createTime == null ? 43 : $createTime.hashCode());
      Object $updateTime = this.getUpdateTime();
      result = result * 59 + ($updateTime == null ? 43 : $updateTime.hashCode());
      return result;
   }

   public String toString() {
      Long var10000 = this.getId();
      return "OrderSimpleResDTO(id=" + var10000 + ", ordersCode=" + this.getOrdersCode() + ", serveItemId=" + this.getServeItemId() + ", serveItemName=" + this.getServeItemName() + ", serveItemImg=" + this.getServeItemImg() + ", serveId=" + this.getServeId() + ", ordersStatus=" + this.getOrdersStatus() + ", payStatus=" + this.getPayStatus() + ", refundStatus=" + this.getRefundStatus() + ", evaluationStatus=" + this.getEvaluationStatus() + ", price=" + String.valueOf(this.getPrice()) + ", purNum=" + this.getPurNum() + ", totalAmount=" + String.valueOf(this.getTotalAmount()) + ", realPayAmount=" + String.valueOf(this.getRealPayAmount()) + ", serveAddress=" + this.getServeAddress() + ", contactsPhone=" + this.getContactsPhone() + ", contactsName=" + this.getContactsName() + ", serveStartTime=" + String.valueOf(this.getServeStartTime()) + ", serveEndTime=" + String.valueOf(this.getServeEndTime()) + ", sortBy=" + this.getSortBy() + ", createTime=" + String.valueOf(this.getCreateTime()) + ", updateTime=" + String.valueOf(this.getUpdateTime()) + ")";
   }
}
