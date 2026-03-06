package com.microservice.order.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.microservice.common.api.Result;
import com.microservice.order.dto.OrderCreateRequest;
import com.microservice.order.dto.OrderResponse;
import com.microservice.order.dto.OrderUpdateRequest;
import com.microservice.order.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public Result<Long> create(@RequestBody @Valid OrderCreateRequest request) {
        return Result.success(orderService.createOrder(request));
    }

    @PutMapping
    public Result<Void> update(@RequestBody @Valid OrderUpdateRequest request) {
        orderService.updateOrder(request);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        orderService.deleteOrder(id);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<OrderResponse> getById(@PathVariable Long id) {
        return Result.success(orderService.getById(id).orElse(null));
    }

    @GetMapping
    public Result<Page<OrderResponse>> page(@RequestParam(defaultValue = "1") long pageNum,
                                            @RequestParam(defaultValue = "10") long pageSize) {
        return Result.success(orderService.pageOrders(pageNum, pageSize));
    }
}
