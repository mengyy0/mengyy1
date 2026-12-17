package com.jzo2o.api.operation.utils;

import java.math.BigDecimal;

public class RegionUtils {
   public static BigDecimal calculateCommissionRate(Integer userType, Double institutionStaffCommissionRate, Double serveStaffCommissionRate) {
      if (userType.equals(3) && institutionStaffCommissionRate != null) {
         return new BigDecimal(institutionStaffCommissionRate / (double)100.0F);
      } else {
         return userType.equals(2) && serveStaffCommissionRate != null ? new BigDecimal(serveStaffCommissionRate / (double)100.0F) : BigDecimal.ZERO;
      }
   }
}
