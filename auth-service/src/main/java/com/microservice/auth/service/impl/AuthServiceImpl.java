package com.microservice.auth.service.impl;

import com.microservice.auth.client.UserClient;
import com.microservice.auth.dto.LoginRequest;
import com.microservice.auth.dto.LoginResponse;
import com.microservice.auth.service.AuthService;
import com.microservice.common.api.Result;
import com.microservice.common.exception.BizException;
import com.microservice.common.util.IdUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private static final long EXPIRES_SECONDS = 2 * 60 * 60;

    private final UserClient userClient;

    @Override
    public LoginResponse login(LoginRequest request) {
        Result<Map<String, Object>> userResult = userClient.getByUsername(request.getUsername());
        if (userResult.getData() == null) {
            throw new BizException("username or password incorrect");
        }

        String mockToken = "mock-token-" + IdUtil.uuid();
        return new LoginResponse(mockToken, "Bearer", EXPIRES_SECONDS);
    }
}
