package com.microservice.user.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.microservice.user.dto.UserCreateRequest;
import com.microservice.user.dto.UserResponse;
import com.microservice.user.dto.UserUpdateRequest;
import com.microservice.user.entity.UserEntity;

import java.util.Optional;

public interface UserService extends IService<UserEntity> {

    Long createUser(UserCreateRequest request);

    void updateUser(UserUpdateRequest request);

    void deleteUser(Long id);

    Optional<UserResponse> getById(Long id);

    Optional<UserResponse> getByUsername(String username);

    Page<UserResponse> pageUsers(long pageNum, long pageSize);
}
