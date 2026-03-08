package com.ecommerce.user_service.service;

import java.util.List;

import com.ecommerce.user_service.dto.LoginUserRequest;
import com.ecommerce.user_service.dto.RegisterUserRequest;
import com.ecommerce.user_service.dto.UserResponse;

public interface UserService {

    UserResponse register(RegisterUserRequest registerUserRequest);
    UserResponse login(LoginUserRequest loginUserRequest);
    UserResponse getUserById(Long id);
    UserResponse getUserByName(String name);
    UserResponse getUserByEmail(String email);
    List<UserResponse> getAllUsers();
}
