package com.microservice.gateway.config;

import com.microservice.common.constant.CommonConstants;
import com.microservice.common.util.IdUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Slf4j
@Component
public class RequestTraceFilter implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String requestId = exchange.getRequest().getHeaders().getFirst(CommonConstants.HEADER_REQUEST_ID);
        if (requestId == null || requestId.isBlank()) {
            requestId = IdUtil.uuid();
        }

        ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
            .headers(headers -> headers.set(CommonConstants.HEADER_REQUEST_ID, requestId))
            .build();

        log.info("gateway requestId={}, method={}, path={}", requestId, mutatedRequest.getMethod(), mutatedRequest.getURI().getPath());
        return chain.filter(exchange.mutate().request(mutatedRequest).build());
    }

    @Override
    public int getOrder() {
        return -100;
    }
}
