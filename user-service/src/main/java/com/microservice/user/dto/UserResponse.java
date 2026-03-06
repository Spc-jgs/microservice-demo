package com.microservice.user.dto;

import lombok.Data;

@Data
public class UserResponse {

    private Long id;

    private String username;

    private String nickname;

    private Integer status;
}
