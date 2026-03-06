package com.microservice.order.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderUpdateRequest {

    @NotNull(message = "id is required")
    private Long id;

    private Integer status;
}
