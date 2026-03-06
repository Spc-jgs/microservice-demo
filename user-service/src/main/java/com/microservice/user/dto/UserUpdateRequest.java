package com.microservice.user.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserUpdateRequest {

    @NotNull(message = "id is required")
    private Long id;

    private String nickname;

    private Integer status;
}
