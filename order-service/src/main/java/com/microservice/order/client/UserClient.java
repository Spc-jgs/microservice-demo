package com.microservice.order.client;

import com.microservice.common.api.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;

@FeignClient(name = "user-service", path = "/api/users/internal")
public interface UserClient {

    @GetMapping("/{id}")
    Result<Map<String, Object>> getUserById(@PathVariable("id") Long id);
}
