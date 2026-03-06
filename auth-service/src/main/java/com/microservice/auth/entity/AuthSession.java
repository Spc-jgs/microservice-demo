package com.microservice.auth.entity;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class AuthSession {

    private String token;
    private Long userId;
    private LocalDateTime expiredAt;
}
