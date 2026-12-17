package com.jzo2o.api.foundations.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("区域业务设置请求DTO")
public class RegionBusinessSettingReqDTO {
   @ApiModelProperty("区域id")
   private Long id;
   @ApiModelProperty("机构佣金人员比例")
   private Double institutionStaffCommissionRate;
   @ApiModelProperty("服务人员佣金比例")
   private Double serveStaffCommissionRate;
   @ApiModelProperty("机构人员服务范围距离")
   private Double institutionStaffServeDistance;
   @ApiModelProperty("服务人员服务范围距离")
   private Double serveStaffServeDistance;
   @ApiModelProperty("抢单转派单时间,单位分钟")
   private Integer dispatchOrdersDuration;
   @ApiModelProperty("未接单用户提醒间隔时间")
   private Integer noPickUpOrdersWarnDuration;

   public Long getId() {
      return this.id;
   }

   public Double getInstitutionStaffCommissionRate() {
      return this.institutionStaffCommissionRate;
   }

   public Double getServeStaffCommissionRate() {
      return this.serveStaffCommissionRate;
   }

   public Double getInstitutionStaffServeDistance() {
      return this.institutionStaffServeDistance;
   }

   public Double getServeStaffServeDistance() {
      return this.serveStaffServeDistance;
   }

   public Integer getDispatchOrdersDuration() {
      return this.dispatchOrdersDuration;
   }

   public Integer getNoPickUpOrdersWarnDuration() {
      return this.noPickUpOrdersWarnDuration;
   }

   public void setId(final Long id) {
      this.id = id;
   }

   public void setInstitutionStaffCommissionRate(final Double institutionStaffCommissionRate) {
      this.institutionStaffCommissionRate = institutionStaffCommissionRate;
   }

   public void setServeStaffCommissionRate(final Double serveStaffCommissionRate) {
      this.serveStaffCommissionRate = serveStaffCommissionRate;
   }

   public void setInstitutionStaffServeDistance(final Double institutionStaffServeDistance) {
      this.institutionStaffServeDistance = institutionStaffServeDistance;
   }

   public void setServeStaffServeDistance(final Double serveStaffServeDistance) {
      this.serveStaffServeDistance = serveStaffServeDistance;
   }

   public void setDispatchOrdersDuration(final Integer dispatchOrdersDuration) {
      this.dispatchOrdersDuration = dispatchOrdersDuration;
   }

   public void setNoPickUpOrdersWarnDuration(final Integer noPickUpOrdersWarnDuration) {
      this.noPickUpOrdersWarnDuration = noPickUpOrdersWarnDuration;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof RegionBusinessSettingReqDTO)) {
         return false;
      } else {
         RegionBusinessSettingReqDTO other = (RegionBusinessSettingReqDTO)o;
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

            Object this$institutionStaffCommissionRate = this.getInstitutionStaffCommissionRate();
            Object other$institutionStaffCommissionRate = other.getInstitutionStaffCommissionRate();
            if (this$institutionStaffCommissionRate == null) {
               if (other$institutionStaffCommissionRate != null) {
                  return false;
               }
            } else if (!this$institutionStaffCommissionRate.equals(other$institutionStaffCommissionRate)) {
               return false;
            }

            Object this$serveStaffCommissionRate = this.getServeStaffCommissionRate();
            Object other$serveStaffCommissionRate = other.getServeStaffCommissionRate();
            if (this$serveStaffCommissionRate == null) {
               if (other$serveStaffCommissionRate != null) {
                  return false;
               }
            } else if (!this$serveStaffCommissionRate.equals(other$serveStaffCommissionRate)) {
               return false;
            }

            Object this$institutionStaffServeDistance = this.getInstitutionStaffServeDistance();
            Object other$institutionStaffServeDistance = other.getInstitutionStaffServeDistance();
            if (this$institutionStaffServeDistance == null) {
               if (other$institutionStaffServeDistance != null) {
                  return false;
               }
            } else if (!this$institutionStaffServeDistance.equals(other$institutionStaffServeDistance)) {
               return false;
            }

            Object this$serveStaffServeDistance = this.getServeStaffServeDistance();
            Object other$serveStaffServeDistance = other.getServeStaffServeDistance();
            if (this$serveStaffServeDistance == null) {
               if (other$serveStaffServeDistance != null) {
                  return false;
               }
            } else if (!this$serveStaffServeDistance.equals(other$serveStaffServeDistance)) {
               return false;
            }

            Object this$dispatchOrdersDuration = this.getDispatchOrdersDuration();
            Object other$dispatchOrdersDuration = other.getDispatchOrdersDuration();
            if (this$dispatchOrdersDuration == null) {
               if (other$dispatchOrdersDuration != null) {
                  return false;
               }
            } else if (!this$dispatchOrdersDuration.equals(other$dispatchOrdersDuration)) {
               return false;
            }

            Object this$noPickUpOrdersWarnDuration = this.getNoPickUpOrdersWarnDuration();
            Object other$noPickUpOrdersWarnDuration = other.getNoPickUpOrdersWarnDuration();
            if (this$noPickUpOrdersWarnDuration == null) {
               if (other$noPickUpOrdersWarnDuration != null) {
                  return false;
               }
            } else if (!this$noPickUpOrdersWarnDuration.equals(other$noPickUpOrdersWarnDuration)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof RegionBusinessSettingReqDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $id = this.getId();
      result = result * 59 + ($id == null ? 43 : $id.hashCode());
      Object $institutionStaffCommissionRate = this.getInstitutionStaffCommissionRate();
      result = result * 59 + ($institutionStaffCommissionRate == null ? 43 : $institutionStaffCommissionRate.hashCode());
      Object $serveStaffCommissionRate = this.getServeStaffCommissionRate();
      result = result * 59 + ($serveStaffCommissionRate == null ? 43 : $serveStaffCommissionRate.hashCode());
      Object $institutionStaffServeDistance = this.getInstitutionStaffServeDistance();
      result = result * 59 + ($institutionStaffServeDistance == null ? 43 : $institutionStaffServeDistance.hashCode());
      Object $serveStaffServeDistance = this.getServeStaffServeDistance();
      result = result * 59 + ($serveStaffServeDistance == null ? 43 : $serveStaffServeDistance.hashCode());
      Object $dispatchOrdersDuration = this.getDispatchOrdersDuration();
      result = result * 59 + ($dispatchOrdersDuration == null ? 43 : $dispatchOrdersDuration.hashCode());
      Object $noPickUpOrdersWarnDuration = this.getNoPickUpOrdersWarnDuration();
      result = result * 59 + ($noPickUpOrdersWarnDuration == null ? 43 : $noPickUpOrdersWarnDuration.hashCode());
      return result;
   }

   public String toString() {
      Long var10000 = this.getId();
      return "RegionBusinessSettingReqDTO(id=" + var10000 + ", institutionStaffCommissionRate=" + this.getInstitutionStaffCommissionRate() + ", serveStaffCommissionRate=" + this.getServeStaffCommissionRate() + ", institutionStaffServeDistance=" + this.getInstitutionStaffServeDistance() + ", serveStaffServeDistance=" + this.getServeStaffServeDistance() + ", dispatchOrdersDuration=" + this.getDispatchOrdersDuration() + ", noPickUpOrdersWarnDuration=" + this.getNoPickUpOrdersWarnDuration() + ")";
   }
}
