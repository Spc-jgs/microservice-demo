package com.microservice.order.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.microservice.common.exception.BizException;
import com.microservice.common.util.IdUtil;
import com.microservice.order.client.UserClient;
import com.microservice.order.dto.OrderCreateRequest;
import com.microservice.order.dto.OrderResponse;
import com.microservice.order.dto.OrderUpdateRequest;
import com.microservice.order.entity.OrderEntity;
import com.microservice.order.mapper.OrderMapper;
import com.microservice.order.service.OrderService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, OrderEntity> implements OrderService {

    private final UserClient userClient;

    public OrderServiceImpl(UserClient userClient) {
        this.userClient = userClient;
    }

    @Override
    public Long createOrder(OrderCreateRequest request) {
        Map<String, Object> user = userClient.getUserById(request.getUserId()).getData();
        if (user == null) {
            throw new BizException("user not found, cannot create order");
        }

        OrderEntity entity = new OrderEntity();
        entity.setOrderNo("OD" + IdUtil.uuid().substring(0, 16));
        entity.setUserId(request.getUserId());
        entity.setAmount(request.getAmount());
        entity.setStatus(1);
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());
        save(entity);
        return entity.getId();
    }

    @Override
    public void updateOrder(OrderUpdateRequest request) {
        OrderEntity entity = getById(request.getId());
        if (entity == null) {
            throw new BizException("order not found");
        }
        if (request.getStatus() != null) {
            entity.setStatus(request.getStatus());
        }
        entity.setUpdatedAt(LocalDateTime.now());
        updateById(entity);
    }

    @Override
    public void deleteOrder(Long id) {
        removeById(id);
    }

    @Override
    public Optional<OrderResponse> getById(Long id) {
        return Optional.ofNullable(toResponse(super.getById(id)));
    }

    @Override
    public Page<OrderResponse> pageOrders(long pageNum, long pageSize) {
        Page<OrderEntity> entityPage = page(Page.of(pageNum, pageSize));
        Page<OrderResponse> responsePage = Page.of(pageNum, pageSize, entityPage.getTotal());
        responsePage.setRecords(entityPage.getRecords().stream().map(this::toResponse).toList());
        return responsePage;
    }

    private OrderResponse toResponse(OrderEntity entity) {
        if (entity == null) {
            return null;
        }
        OrderResponse response = new OrderResponse();
        BeanUtils.copyProperties(entity, response);
        return response;
    }
}
