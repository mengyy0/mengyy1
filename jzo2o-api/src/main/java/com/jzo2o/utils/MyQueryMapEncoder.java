package com.jzo2o.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import feign.QueryMapEncoder;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class MyQueryMapEncoder implements QueryMapEncoder {
   private static final ObjectMapper objectMapper = new ObjectMapper();

   public Map<String, Object> encode(Object o) {
      try {
         String s = objectMapper.writeValueAsString(o);
         return (Map)objectMapper.readValue(s, Map.class);
      } catch (JsonProcessingException e) {
         throw new RuntimeException(e);
      }
   }

   static {
      JavaTimeModule javaTimeModule = new JavaTimeModule();
      DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
      javaTimeModule.addSerializer(LocalDateTime.class, new LocalDateTimeSerializer(dateTimeFormatter));
      objectMapper.registerModule(javaTimeModule);
   }
}
