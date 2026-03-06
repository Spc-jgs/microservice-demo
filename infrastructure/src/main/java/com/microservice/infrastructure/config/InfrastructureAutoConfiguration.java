package com.microservice.infrastructure.config;

import com.microservice.common.constant.CommonConstants;
import com.microservice.common.util.IdUtil;
import feign.Logger;
import feign.RequestInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InfrastructureAutoConfiguration {

    @Bean
    public RequestInterceptor requestIdInterceptor() {
        return template -> {
            if (!template.headers().containsKey(CommonConstants.HEADER_REQUEST_ID)) {
                template.header(CommonConstants.HEADER_REQUEST_ID, IdUtil.uuid());
            }
        };
    }

    @Bean
    public Logger.Level feignLoggerLevel() {
        return Logger.Level.BASIC;
    }
}
