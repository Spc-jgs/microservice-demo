package com.microservice.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.microservice.common.exception.BizException;
import com.microservice.user.dto.UserCreateRequest;
import com.microservice.user.dto.UserResponse;
import com.microservice.user.dto.UserUpdateRequest;
import com.microservice.user.entity.UserEntity;
import com.microservice.user.mapper.UserMapper;
import com.microservice.user.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, UserEntity> implements UserService {

    @Override
    public Long createUser(UserCreateRequest request) {
        boolean exists = lambdaQuery().eq(UserEntity::getUsername, request.getUsername()).exists();
        if (exists) {
            throw new BizException("username already exists");
        }

        UserEntity entity = new UserEntity();
        entity.setUsername(request.getUsername());
        entity.setPassword(request.getPassword());
        entity.setNickname(request.getNickname());
        entity.setStatus(1);
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());
        save(entity);
        return entity.getId();
    }

    @Override
    public void updateUser(UserUpdateRequest request) {
        UserEntity entity = getById(request.getId());
        if (entity == null) {
            throw new BizException("user not found");
        }

        if (StringUtils.hasText(request.getNickname())) {
            entity.setNickname(request.getNickname());
        }
        if (request.getStatus() != null) {
            entity.setStatus(request.getStatus());
        }
        entity.setUpdatedAt(LocalDateTime.now());
        updateById(entity);
    }

    @Override
    public void deleteUser(Long id) {
        removeById(id);
    }

    @Override
    public Optional<UserResponse> getById(Long id) {
        return Optional.ofNullable(toResponse(super.getById(id)));
    }

    @Override
    public Optional<UserResponse> getByUsername(String username) {
        LambdaQueryWrapper<UserEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserEntity::getUsername, username);
        return Optional.ofNullable(toResponse(getOne(wrapper)));
    }

    @Override
    public Page<UserResponse> pageUsers(long pageNum, long pageSize) {
        Page<UserEntity> entityPage = page(Page.of(pageNum, pageSize));
        Page<UserResponse> responsePage = Page.of(pageNum, pageSize, entityPage.getTotal());
        responsePage.setRecords(entityPage.getRecords().stream().map(this::toResponse).toList());
        return responsePage;
    }

    private UserResponse toResponse(UserEntity entity) {
        if (entity == null) {
            return null;
        }
        UserResponse response = new UserResponse();
        BeanUtils.copyProperties(entity, response);
        return response;
    }
}
