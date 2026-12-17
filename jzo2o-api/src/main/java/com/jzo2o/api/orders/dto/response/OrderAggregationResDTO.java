package com.jzo2o.api.orders.dto.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@ApiModel("订单聚合响应数据")
public class OrderAggregationResDTO {
   @ApiModelProperty("订单id")
   private Long id;
   /** @deprecated */
   @Deprecated
   @ApiModelProperty("订单编码")
   private String ordersCode;
   @ApiModelProperty("服务项id")
   private Long serveItemId;
   @ApiModelProperty("服务项名称")
   private String serveItemName;
   @ApiModelProperty("服务单位")
   private Integer unit;
   @ApiModelProperty("服务id")
   private Long serveId;
   @ApiModelProperty("订单状态，0：待支付，100：派单中，200：待服务，300：服务中，400：待评价，500：订单完成，600：订单取消，700已退单")
   private Integer ordersStatus;
   @ApiModelProperty("支付状态，0：待支付，1：支付成功")
   private Integer payStatus;
   @ApiModelProperty("退款状态，0：发起退款，1：退款中，2：退款成功  3：退款失败")
   private Integer refundStatus;
   @ApiModelProperty("单价")
   private BigDecimal price;
   @ApiModelProperty("购买数量")
   private Integer purNum;
   @ApiModelProperty("实际支付金额")
   private BigDecimal realPayAmount;
   @ApiModelProperty("服务详细地址")
   private String serveAddress;
   @ApiModelProperty("联系人手机号")
   private String contactsPhone;
   @ApiModelProperty("联系人姓名")
   private String contactsName;
   @ApiModelProperty("服务人id，机构接单则该id为机构下属服务人员")
   private String serverId;
   @ApiModelProperty("服务人姓名")
   private String serverName;
   @ApiModelProperty("服务开始时间")
   private LocalDateTime serveStartTime;
   @ApiModelProperty("服务结束时间")
   private LocalDateTime serveEndTime;
   @ApiModelProperty("服务实际开始时间")
   private LocalDateTime realServeStartTime;
   @ApiModelProperty("服务实际结束时间")
   private LocalDateTime realServeEndTime;
   @ApiModelProperty("服务前照片")
   private List<String> serveBeforeImgs;
   @ApiModelProperty("服务后照片")
   private List<String> serveAfterImgs;
   @ApiModelProperty("服务前说明")
   private String serveBeforeIllustrate;
   @ApiModelProperty("服务后说明")
   private String serveAfterIllustrate;
   @ApiModelProperty("创建时间")
   private LocalDateTime createTime;
   @ApiModelProperty("更新时间")
   private LocalDateTime updateTime;
   @ApiModelProperty("订单进度条")
   private List<OrderProgress> orderProgressList;

   public Long getId() {
      return this.id;
   }

   /** @deprecated */
   @Deprecated
   public String getOrdersCode() {
      return this.ordersCode;
   }

   public Long getServeItemId() {
      return this.serveItemId;
   }

   public String getServeItemName() {
      return this.serveItemName;
   }

   public Integer getUnit() {
      return this.unit;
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

   public BigDecimal getPrice() {
      return this.price;
   }

   public Integer getPurNum() {
      return this.purNum;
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

   public String getServerId() {
      return this.serverId;
   }

   public String getServerName() {
      return this.serverName;
   }

   public LocalDateTime getServeStartTime() {
      return this.serveStartTime;
   }

   public LocalDateTime getServeEndTime() {
      return this.serveEndTime;
   }

   public LocalDateTime getRealServeStartTime() {
      return this.realServeStartTime;
   }

   public LocalDateTime getRealServeEndTime() {
      return this.realServeEndTime;
   }

   public List<String> getServeBeforeImgs() {
      return this.serveBeforeImgs;
   }

   public List<String> getServeAfterImgs() {
      return this.serveAfterImgs;
   }

   public String getServeBeforeIllustrate() {
      return this.serveBeforeIllustrate;
   }

   public String getServeAfterIllustrate() {
      return this.serveAfterIllustrate;
   }

   public LocalDateTime getCreateTime() {
      return this.createTime;
   }

   public LocalDateTime getUpdateTime() {
      return this.updateTime;
   }

   public List<OrderProgress> getOrderProgressList() {
      return this.orderProgressList;
   }

   public void setId(final Long id) {
      this.id = id;
   }

   /** @deprecated */
   @Deprecated
   public void setOrdersCode(final String ordersCode) {
      this.ordersCode = ordersCode;
   }

   public void setServeItemId(final Long serveItemId) {
      this.serveItemId = serveItemId;
   }

   public void setServeItemName(final String serveItemName) {
      this.serveItemName = serveItemName;
   }

   public void setUnit(final Integer unit) {
      this.unit = unit;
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

   public void setPrice(final BigDecimal price) {
      this.price = price;
   }

   public void setPurNum(final Integer purNum) {
      this.purNum = purNum;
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

   public void setServerId(final String serverId) {
      this.serverId = serverId;
   }

   public void setServerName(final String serverName) {
      this.serverName = serverName;
   }

   public void setServeStartTime(final LocalDateTime serveStartTime) {
      this.serveStartTime = serveStartTime;
   }

   public void setServeEndTime(final LocalDateTime serveEndTime) {
      this.serveEndTime = serveEndTime;
   }

   public void setRealServeStartTime(final LocalDateTime realServeStartTime) {
      this.realServeStartTime = realServeStartTime;
   }

   public void setRealServeEndTime(final LocalDateTime realServeEndTime) {
      this.realServeEndTime = realServeEndTime;
   }

   public void setServeBeforeImgs(final List<String> serveBeforeImgs) {
      this.serveBeforeImgs = serveBeforeImgs;
   }

   public void setServeAfterImgs(final List<String> serveAfterImgs) {
      this.serveAfterImgs = serveAfterImgs;
   }

   public void setServeBeforeIllustrate(final String serveBeforeIllustrate) {
      this.serveBeforeIllustrate = serveBeforeIllustrate;
   }

   public void setServeAfterIllustrate(final String serveAfterIllustrate) {
      this.serveAfterIllustrate = serveAfterIllustrate;
   }

   public void setCreateTime(final LocalDateTime createTime) {
      this.createTime = createTime;
   }

   public void setUpdateTime(final LocalDateTime updateTime) {
      this.updateTime = updateTime;
   }

   public void setOrderProgressList(final List<OrderProgress> orderProgressList) {
      this.orderProgressList = orderProgressList;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof OrderAggregationResDTO)) {
         return false;
      } else {
         OrderAggregationResDTO other = (OrderAggregationResDTO)o;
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

            Object this$unit = this.getUnit();
            Object other$unit = other.getUnit();
            if (this$unit == null) {
               if (other$unit != null) {
                  return false;
               }
            } else if (!this$unit.equals(other$unit)) {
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

            Object this$purNum = this.getPurNum();
            Object other$purNum = other.getPurNum();
            if (this$purNum == null) {
               if (other$purNum != null) {
                  return false;
               }
            } else if (!this$purNum.equals(other$purNum)) {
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

            Object this$price = this.getPrice();
            Object other$price = other.getPrice();
            if (this$price == null) {
               if (other$price != null) {
                  return false;
               }
            } else if (!this$price.equals(other$price)) {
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

            Object this$serverId = this.getServerId();
            Object other$serverId = other.getServerId();
            if (this$serverId == null) {
               if (other$serverId != null) {
                  return false;
               }
            } else if (!this$serverId.equals(other$serverId)) {
               return false;
            }

            Object this$serverName = this.getServerName();
            Object other$serverName = other.getServerName();
            if (this$serverName == null) {
               if (other$serverName != null) {
                  return false;
               }
            } else if (!this$serverName.equals(other$serverName)) {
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

            Object this$realServeStartTime = this.getRealServeStartTime();
            Object other$realServeStartTime = other.getRealServeStartTime();
            if (this$realServeStartTime == null) {
               if (other$realServeStartTime != null) {
                  return false;
               }
            } else if (!this$realServeStartTime.equals(other$realServeStartTime)) {
               return false;
            }

            Object this$realServeEndTime = this.getRealServeEndTime();
            Object other$realServeEndTime = other.getRealServeEndTime();
            if (this$realServeEndTime == null) {
               if (other$realServeEndTime != null) {
                  return false;
               }
            } else if (!this$realServeEndTime.equals(other$realServeEndTime)) {
               return false;
            }

            Object this$serveBeforeImgs = this.getServeBeforeImgs();
            Object other$serveBeforeImgs = other.getServeBeforeImgs();
            if (this$serveBeforeImgs == null) {
               if (other$serveBeforeImgs != null) {
                  return false;
               }
            } else if (!this$serveBeforeImgs.equals(other$serveBeforeImgs)) {
               return false;
            }

            Object this$serveAfterImgs = this.getServeAfterImgs();
            Object other$serveAfterImgs = other.getServeAfterImgs();
            if (this$serveAfterImgs == null) {
               if (other$serveAfterImgs != null) {
                  return false;
               }
            } else if (!this$serveAfterImgs.equals(other$serveAfterImgs)) {
               return false;
            }

            Object this$serveBeforeIllustrate = this.getServeBeforeIllustrate();
            Object other$serveBeforeIllustrate = other.getServeBeforeIllustrate();
            if (this$serveBeforeIllustrate == null) {
               if (other$serveBeforeIllustrate != null) {
                  return false;
               }
            } else if (!this$serveBeforeIllustrate.equals(other$serveBeforeIllustrate)) {
               return false;
            }

            Object this$serveAfterIllustrate = this.getServeAfterIllustrate();
            Object other$serveAfterIllustrate = other.getServeAfterIllustrate();
            if (this$serveAfterIllustrate == null) {
               if (other$serveAfterIllustrate != null) {
                  return false;
               }
            } else if (!this$serveAfterIllustrate.equals(other$serveAfterIllustrate)) {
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

            Object this$orderProgressList = this.getOrderProgressList();
            Object other$orderProgressList = other.getOrderProgressList();
            if (this$orderProgressList == null) {
               if (other$orderProgressList != null) {
                  return false;
               }
            } else if (!this$orderProgressList.equals(other$orderProgressList)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof OrderAggregationResDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $id = this.getId();
      result = result * 59 + ($id == null ? 43 : $id.hashCode());
      Object $serveItemId = this.getServeItemId();
      result = result * 59 + ($serveItemId == null ? 43 : $serveItemId.hashCode());
      Object $unit = this.getUnit();
      result = result * 59 + ($unit == null ? 43 : $unit.hashCode());
      Object $serveId = this.getServeId();
      result = result * 59 + ($serveId == null ? 43 : $serveId.hashCode());
      Object $ordersStatus = this.getOrdersStatus();
      result = result * 59 + ($ordersStatus == null ? 43 : $ordersStatus.hashCode());
      Object $payStatus = this.getPayStatus();
      result = result * 59 + ($payStatus == null ? 43 : $payStatus.hashCode());
      Object $refundStatus = this.getRefundStatus();
      result = result * 59 + ($refundStatus == null ? 43 : $refundStatus.hashCode());
      Object $purNum = this.getPurNum();
      result = result * 59 + ($purNum == null ? 43 : $purNum.hashCode());
      Object $ordersCode = this.getOrdersCode();
      result = result * 59 + ($ordersCode == null ? 43 : $ordersCode.hashCode());
      Object $serveItemName = this.getServeItemName();
      result = result * 59 + ($serveItemName == null ? 43 : $serveItemName.hashCode());
      Object $price = this.getPrice();
      result = result * 59 + ($price == null ? 43 : $price.hashCode());
      Object $realPayAmount = this.getRealPayAmount();
      result = result * 59 + ($realPayAmount == null ? 43 : $realPayAmount.hashCode());
      Object $serveAddress = this.getServeAddress();
      result = result * 59 + ($serveAddress == null ? 43 : $serveAddress.hashCode());
      Object $contactsPhone = this.getContactsPhone();
      result = result * 59 + ($contactsPhone == null ? 43 : $contactsPhone.hashCode());
      Object $contactsName = this.getContactsName();
      result = result * 59 + ($contactsName == null ? 43 : $contactsName.hashCode());
      Object $serverId = this.getServerId();
      result = result * 59 + ($serverId == null ? 43 : $serverId.hashCode());
      Object $serverName = this.getServerName();
      result = result * 59 + ($serverName == null ? 43 : $serverName.hashCode());
      Object $serveStartTime = this.getServeStartTime();
      result = result * 59 + ($serveStartTime == null ? 43 : $serveStartTime.hashCode());
      Object $serveEndTime = this.getServeEndTime();
      result = result * 59 + ($serveEndTime == null ? 43 : $serveEndTime.hashCode());
      Object $realServeStartTime = this.getRealServeStartTime();
      result = result * 59 + ($realServeStartTime == null ? 43 : $realServeStartTime.hashCode());
      Object $realServeEndTime = this.getRealServeEndTime();
      result = result * 59 + ($realServeEndTime == null ? 43 : $realServeEndTime.hashCode());
      Object $serveBeforeImgs = this.getServeBeforeImgs();
      result = result * 59 + ($serveBeforeImgs == null ? 43 : $serveBeforeImgs.hashCode());
      Object $serveAfterImgs = this.getServeAfterImgs();
      result = result * 59 + ($serveAfterImgs == null ? 43 : $serveAfterImgs.hashCode());
      Object $serveBeforeIllustrate = this.getServeBeforeIllustrate();
      result = result * 59 + ($serveBeforeIllustrate == null ? 43 : $serveBeforeIllustrate.hashCode());
      Object $serveAfterIllustrate = this.getServeAfterIllustrate();
      result = result * 59 + ($serveAfterIllustrate == null ? 43 : $serveAfterIllustrate.hashCode());
      Object $createTime = this.getCreateTime();
      result = result * 59 + ($createTime == null ? 43 : $createTime.hashCode());
      Object $updateTime = this.getUpdateTime();
      result = result * 59 + ($updateTime == null ? 43 : $updateTime.hashCode());
      Object $orderProgressList = this.getOrderProgressList();
      result = result * 59 + ($orderProgressList == null ? 43 : $orderProgressList.hashCode());
      return result;
   }

   public String toString() {
      Long var10000 = this.getId();
      return "OrderAggregationResDTO(id=" + var10000 + ", ordersCode=" + this.getOrdersCode() + ", serveItemId=" + this.getServeItemId() + ", serveItemName=" + this.getServeItemName() + ", unit=" + this.getUnit() + ", serveId=" + this.getServeId() + ", ordersStatus=" + this.getOrdersStatus() + ", payStatus=" + this.getPayStatus() + ", refundStatus=" + this.getRefundStatus() + ", price=" + String.valueOf(this.getPrice()) + ", purNum=" + this.getPurNum() + ", realPayAmount=" + String.valueOf(this.getRealPayAmount()) + ", serveAddress=" + this.getServeAddress() + ", contactsPhone=" + this.getContactsPhone() + ", contactsName=" + this.getContactsName() + ", serverId=" + this.getServerId() + ", serverName=" + this.getServerName() + ", serveStartTime=" + String.valueOf(this.getServeStartTime()) + ", serveEndTime=" + String.valueOf(this.getServeEndTime()) + ", realServeStartTime=" + String.valueOf(this.getRealServeStartTime()) + ", realServeEndTime=" + String.valueOf(this.getRealServeEndTime()) + ", serveBeforeImgs=" + String.valueOf(this.getServeBeforeImgs()) + ", serveAfterImgs=" + String.valueOf(this.getServeAfterImgs()) + ", serveBeforeIllustrate=" + this.getServeBeforeIllustrate() + ", serveAfterIllustrate=" + this.getServeAfterIllustrate() + ", createTime=" + String.valueOf(this.getCreateTime()) + ", updateTime=" + String.valueOf(this.getUpdateTime()) + ", orderProgressList=" + String.valueOf(this.getOrderProgressList()) + ")";
   }

   public static class OrderProgress {
      @ApiModelProperty("订单状态，0：待支付，100：派单中，200：待服务，300：服务中，400：待评价，500：订单完成，600：订单取消，700已退单")
      private Integer status;
      @ApiModelProperty("时间")
      private LocalDateTime dateTime;

      public Integer getStatus() {
         return this.status;
      }

      public LocalDateTime getDateTime() {
         return this.dateTime;
      }

      public void setStatus(final Integer status) {
         this.status = status;
      }

      public void setDateTime(final LocalDateTime dateTime) {
         this.dateTime = dateTime;
      }

      public boolean equals(final Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof OrderProgress)) {
            return false;
         } else {
            OrderProgress other = (OrderProgress)o;
            if (!other.canEqual(this)) {
               return false;
            } else {
               Object this$status = this.getStatus();
               Object other$status = other.getStatus();
               if (this$status == null) {
                  if (other$status != null) {
                     return false;
                  }
               } else if (!this$status.equals(other$status)) {
                  return false;
               }

               Object this$dateTime = this.getDateTime();
               Object other$dateTime = other.getDateTime();
               if (this$dateTime == null) {
                  if (other$dateTime != null) {
                     return false;
                  }
               } else if (!this$dateTime.equals(other$dateTime)) {
                  return false;
               }

               return true;
            }
         }
      }

      protected boolean canEqual(final Object other) {
         return other instanceof OrderProgress;
      }

      public int hashCode() {
         int PRIME = 59;
         int result = 1;
         Object $status = this.getStatus();
         result = result * 59 + ($status == null ? 43 : $status.hashCode());
         Object $dateTime = this.getDateTime();
         result = result * 59 + ($dateTime == null ? 43 : $dateTime.hashCode());
         return result;
      }

      public String toString() {
         Integer var10000 = this.getStatus();
         return "OrderAggregationResDTO.OrderProgress(status=" + var10000 + ", dateTime=" + String.valueOf(this.getDateTime()) + ")";
      }

      public OrderProgress() {
      }

      public OrderProgress(final Integer status, final LocalDateTime dateTime) {
         this.status = status;
         this.dateTime = dateTime;
      }
   }
}
