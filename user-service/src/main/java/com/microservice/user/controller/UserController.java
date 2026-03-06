package com.microservice.user.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.microservice.common.api.Result;
import com.microservice.user.dto.UserCreateRequest;
import com.microservice.user.dto.UserResponse;
import com.microservice.user.dto.UserUpdateRequest;
import com.microservice.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @PostMapping
    public Result<Long> create(@RequestBody @Valid UserCreateRequest request) {
        return Result.success(userService.createUser(request));
    }

    @PutMapping
    public Result<Void> update(@RequestBody @Valid UserUpdateRequest request) {
        userService.updateUser(request);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        userService.deleteUser(id);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<UserResponse> getById(@PathVariable Long id) {
        return Result.success(userService.getById(id).orElse(null));
    }

    @GetMapping
    public Result<Page<UserResponse>> page(@RequestParam(defaultValue = "1") long pageNum,
                                           @RequestParam(defaultValue = "10") long pageSize) {
        return Result.success(userService.pageUsers(pageNum, pageSize));
    }

    @GetMapping("/internal/by-username/{username}")
    public Result<Map<String, Object>> getByUsername(@PathVariable String username) {
        return Result.success(userService.getByUsername(username)
            .map(resp -> Map.of("id", resp.getId(), "username", resp.getUsername(), "status", resp.getStatus()))
            .orElse(null));
    }

    @GetMapping("/internal/{id}")
    public Result<Map<String, Object>> getUserForOrder(@PathVariable Long id) {
        return Result.success(userService.getById(id)
            .map(resp -> Map.of("id", resp.getId(), "username", resp.getUsername(), "status", resp.getStatus()))
            .orElse(null));
    }
}
