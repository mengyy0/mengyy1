package com.jzo2o.api.customer.dto.response;

import java.util.Map;

public class EvaluationScoreResDTO {
   private Map<String, Double> scoreMap;

   public Map<String, Double> getScoreMap() {
      return this.scoreMap;
   }

   public void setScoreMap(final Map<String, Double> scoreMap) {
      this.scoreMap = scoreMap;
   }

   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof EvaluationScoreResDTO)) {
         return false;
      } else {
         EvaluationScoreResDTO other = (EvaluationScoreResDTO)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$scoreMap = this.getScoreMap();
            Object other$scoreMap = other.getScoreMap();
            if (this$scoreMap == null) {
               if (other$scoreMap != null) {
                  return false;
               }
            } else if (!this$scoreMap.equals(other$scoreMap)) {
               return false;
            }

            return true;
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof EvaluationScoreResDTO;
   }

   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $scoreMap = this.getScoreMap();
      result = result * 59 + ($scoreMap == null ? 43 : $scoreMap.hashCode());
      return result;
   }

   public String toString() {
      return "EvaluationScoreResDTO(scoreMap=" + String.valueOf(this.getScoreMap()) + ")";
   }

   public EvaluationScoreResDTO() {
   }

   public EvaluationScoreResDTO(final Map<String, Double> scoreMap) {
      this.scoreMap = scoreMap;
   }
}
