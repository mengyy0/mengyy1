package com.jzo2o.api.customer.dto;

import io.swagger.annotations.ApiModelProperty;
import java.time.LocalDateTime;

public class InstitutionUserPageDTO {
   @ApiModelProperty("机构用户id")
   private Long id;
   @ApiModelProperty("账号")
   private String username;
   @ApiModelProperty("姓名")
   private String name;
   @ApiModelProperty("手机号")
   private String phone;
   @ApiModelProperty("上次活跃时间")
   private LocalDateTime lastLoginTime;
   @ApiModelProperty("账号状态")
   private Integer status;
   @ApiModelProperty("认证状态")
   private Integer authStatus;

   public Long getId() {
      return this.id;
   }

   public String getUsername() {
      return this.username;
   }

   public String getName() {
      return this.name;
   }

   public String getPhone() {
      return this.phone;
   }

   public LocalDateTime getLastLoginTime() {
      return this.lastLoginTime;
   }

   public Integer getStatus() {
      return this.status;
   }

   public Integer getAuthStatus() {
      return this.authStatus;
   }

   public void setId(final Long id) {
      this.id = id;
   }

   public void setUsername(final String username) {
      this.username = username;
   }

   public void setName(final String name) {
      this.name = name;
   }

   public void setPhone(final String phone) {
      this.phone = phone;
   }

   public void setLastLoginTime(final LocalDateTime lastLoginTime) {
      this.lastLoginTime = lastLoginTime;
   }

   public void setStatus(final Integer status) {
      this.status = status;
   }

   public void setAuthStatus(final Integer authStatus) {
      this.authStatus = authStatus;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof InstitutionUserPageDTO)) {
         return false;
      } else {
         InstitutionUserPageDTO other = (InstitutionUserPageDTO)o;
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

            Object this$status = this.getStatus();
            Object other$status = other.getStatus();
            if (this$status == null) {
               if (other$status != null) {
                  return false;
               }
            } else if (!this$status.equals(other$status)) {
               return false;
            }

            Object this$authStatus = this.getAuthStatus();
            Object other$authStatus = other.getAuthStatus();
            if (this$authStatus == null) {
               if (other$authStatus != null) {
                  return false;
               }
            } else if (!this$authStatus.equals(other$authStatus)) {
               return false;
            }

            Object this$username = this.getUsername();
            Object other$username = other.getUsername();
            if (this$username == null) {
               if (other$username != null) {
                  return false;
               }
            } else if (!this$username.equals(other$username)) {
               return false;
            }

            Object this$name = this.getName();
            Object other$name = other.getName();
            if (this$name == null) {
               if (other$name != null) {
                  return false;
               }
            } else if (!this$name.equals(other$name)) {
               return false;
            }

            Object this$phone = this.getPhone();
            Object other$phone = other.getPhone();
            if (this$phone == null) {
               if (other$phone != null) {
                  return false;
               }
            } else if (!this$phone.equals(other$phone)) {
               return false;
            }

            Object this$lastLoginTime = this.getLastLoginTime();
            Object other$lastLoginTime = other.getLastLoginTime();
            if (this$lastLoginTime == null) {
               if (other$lastLoginTime != null) {
                  return false;
               }
            } else if (!this$lastLoginTime.equals(other$lastLoginTime)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof InstitutionUserPageDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $id = this.getId();
      result = result * 59 + ($id == null ? 43 : $id.hashCode());
      Object $status = this.getStatus();
      result = result * 59 + ($status == null ? 43 : $status.hashCode());
      Object $authStatus = this.getAuthStatus();
      result = result * 59 + ($authStatus == null ? 43 : $authStatus.hashCode());
      Object $username = this.getUsername();
      result = result * 59 + ($username == null ? 43 : $username.hashCode());
      Object $name = this.getName();
      result = result * 59 + ($name == null ? 43 : $name.hashCode());
      Object $phone = this.getPhone();
      result = result * 59 + ($phone == null ? 43 : $phone.hashCode());
      Object $lastLoginTime = this.getLastLoginTime();
      result = result * 59 + ($lastLoginTime == null ? 43 : $lastLoginTime.hashCode());
      return result;
   }

   public String toString() {
      Long var10000 = this.getId();
      return "InstitutionUserPageDTO(id=" + var10000 + ", username=" + this.getUsername() + ", name=" + this.getName() + ", phone=" + this.getPhone() + ", lastLoginTime=" + String.valueOf(this.getLastLoginTime()) + ", status=" + this.getStatus() + ", authStatus=" + this.getAuthStatus() + ")";
   }
}
