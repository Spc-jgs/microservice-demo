package com.microservice.auth.client;

import com.microservice.common.api.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;

@FeignClient(name = "user-service", path = "/api/users/internal")
public interface UserClient {

    @GetMapping("/by-username/{username}")
    Result<Map<String, Object>> getByUsername(@PathVariable("username") String username);
}
