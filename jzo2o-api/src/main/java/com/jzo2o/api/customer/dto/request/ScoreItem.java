package com.jzo2o.api.customer.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("评价发表评分")
public class ScoreItem {
   @ApiModelProperty(
      value = "评分项id",
      required = true
   )
   private String itemId;
   @ApiModelProperty(
      value = "评分项名称",
      required = true
   )
   private String itemName;
   @ApiModelProperty(
      value = "分数",
      required = true
   )
   private Double score;

   public static ScoreItem defaultScoreItem(String itemId, String itemName) {
      return new ScoreItem(itemId, itemName, (double)5.0F);
   }

   public String getItemId() {
      return this.itemId;
   }

   public String getItemName() {
      return this.itemName;
   }

   public Double getScore() {
      return this.score;
   }

   public void setItemId(final String itemId) {
      this.itemId = itemId;
   }

   public void setItemName(final String itemName) {
      this.itemName = itemName;
   }

   public void setScore(final Double score) {
      this.score = score;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ScoreItem)) {
         return false;
      } else {
         ScoreItem other = (ScoreItem)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$score = this.getScore();
            Object other$score = other.getScore();
            if (this$score == null) {
               if (other$score != null) {
                  return false;
               }
            } else if (!this$score.equals(other$score)) {
               return false;
            }

            Object this$itemId = this.getItemId();
            Object other$itemId = other.getItemId();
            if (this$itemId == null) {
               if (other$itemId != null) {
                  return false;
               }
            } else if (!this$itemId.equals(other$itemId)) {
               return false;
            }

            Object this$itemName = this.getItemName();
            Object other$itemName = other.getItemName();
            if (this$itemName == null) {
               if (other$itemName != null) {
                  return false;
               }
            } else if (!this$itemName.equals(other$itemName)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof ScoreItem;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $score = this.getScore();
      result = result * 59 + ($score == null ? 43 : $score.hashCode());
      Object $itemId = this.getItemId();
      result = result * 59 + ($itemId == null ? 43 : $itemId.hashCode());
      Object $itemName = this.getItemName();
      result = result * 59 + ($itemName == null ? 43 : $itemName.hashCode());
      return result;
   }

   public String toString() {
      String var10000 = this.getItemId();
      return "ScoreItem(itemId=" + var10000 + ", itemName=" + this.getItemName() + ", score=" + this.getScore() + ")";
   }

   public ScoreItem() {
   }

   public ScoreItem(final String itemId, final String itemName, final Double score) {
      this.itemId = itemId;
      this.itemName = itemName;
      this.score = score;
   }
}
