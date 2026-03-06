package com.microservice.order.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.microservice.order.dto.OrderCreateRequest;
import com.microservice.order.dto.OrderResponse;
import com.microservice.order.dto.OrderUpdateRequest;
import com.microservice.order.entity.OrderEntity;

import java.util.Optional;

public interface OrderService extends IService<OrderEntity> {

    Long createOrder(OrderCreateRequest request);

    void updateOrder(OrderUpdateRequest request);

    void deleteOrder(Long id);

    Optional<OrderResponse> getById(Long id);

    Page<OrderResponse> pageOrders(long pageNum, long pageSize);
}
