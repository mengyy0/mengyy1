package com.jzo2o.interceptor;

import com.jzo2o.common.handler.RequestIdHandler;
import com.jzo2o.common.handler.UserInfoHandler;
import com.jzo2o.common.model.CurrentUserInfo;
import com.jzo2o.common.utils.Base64Utils;
import com.jzo2o.common.utils.JsonUtils;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;

@ConditionalOnBean({UserInfoHandler.class, RequestIdHandler.class})
public class FeignInterceptor implements RequestInterceptor {
   private static final Logger log = LoggerFactory.getLogger(FeignInterceptor.class);
   private final UserInfoHandler userInfoHandler;
   private final RequestIdHandler requestIdHandler;

   public FeignInterceptor(UserInfoHandler userInfoHandler, RequestIdHandler requestIdHandler) {
      this.userInfoHandler = userInfoHandler;
      this.requestIdHandler = requestIdHandler;
   }

   public void apply(RequestTemplate requestTemplate) {
      CurrentUserInfo userInfo = this.userInfoHandler.currentUserInfo();
      String userInfoStr = Base64Utils.encodeStr(JsonUtils.toJsonStr(userInfo));
      requestTemplate.header("USER-INFO", new String[]{userInfoStr});
      requestTemplate.header("REQUEST-ORIGIN-FLAG", new String[]{"2"});
      requestTemplate.header("REQUEST-ID", new String[]{this.requestIdHandler.getRequestId()});
   }
}
