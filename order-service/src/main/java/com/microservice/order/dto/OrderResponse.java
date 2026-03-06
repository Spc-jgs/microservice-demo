package com.microservice.order.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderResponse {

    private Long id;

    private String orderNo;

    private Long userId;

    private BigDecimal amount;

    private Integer status;
}
