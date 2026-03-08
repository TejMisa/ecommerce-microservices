package com.ecommerce.user_service.controller;

import com.ecommerce.user_service.dto.LoginUserRequest;
import com.ecommerce.user_service.dto.RegisterUserRequest;
import com.ecommerce.user_service.dto.UserResponse;
import com.ecommerce.user_service.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserService userService;

    // Register
    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(
            @RequestBody RegisterUserRequest request) {
        log.info("Register request received");
        UserResponse response = userService.register(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<UserResponse> login(
            @RequestBody LoginUserRequest request) {
        log.info("Login request received");
        UserResponse response = userService.login(request);
        return ResponseEntity.ok(response);
    }

    // Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(
            @PathVariable Long id) {
        log.info("Get user by id: {}", id);
        UserResponse response = userService.getUserById(id);
        return ResponseEntity.ok(response);
    }

    // Get by Name
    @GetMapping("/name/{name}")
    public ResponseEntity<UserResponse> getUserByName(
            @PathVariable String name) {
        log.info("Get user by name: {}", name);
        UserResponse response = userService.getUserByName(name);
        return ResponseEntity.ok(response);
    }

    // Get by Email
    @GetMapping("/email/{email}")
    public ResponseEntity<UserResponse> getUserByEmail(
            @PathVariable String email) {
        log.info("Get user by email: {}", email);
        UserResponse response = userService.getUserByEmail(email);
        return ResponseEntity.ok(response);
    }

    // Get All
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        log.info("Get all users request");
        List<UserResponse> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }
}