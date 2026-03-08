package com.ecommerce.user_service.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecommerce.user_service.dto.LoginUserRequest;
import com.ecommerce.user_service.dto.RegisterUserRequest;
import com.ecommerce.user_service.dto.UserResponse;
import com.ecommerce.user_service.model.User;
import com.ecommerce.user_service.repository.UserRepository;
import com.ecommerce.user_service.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    
    @Override
    public UserResponse register(RegisterUserRequest registerUserRequest) {
        if(userRepository.existsByEmail(registerUserRequest.getEmail())){
            log.error(" User is Alredy Registerd");
            throw new RuntimeException("User is alredy Registerd Account cannot be created");
        }
        User user = new User();
        user.setName(registerUserRequest.getName());
        user.setEmail(registerUserRequest.getEmail());
        user.setPassword(passwordEncoder.encode(registerUserRequest.getPassword()));

        User userSaved = userRepository.save(user);
        return responseMapper(userSaved,"User Registerd Successfully");
    }

    @Override
    public UserResponse login(LoginUserRequest loginUserRequest) {
        User user=userRepository.findByEmail(loginUserRequest.getEmail()).orElseThrow(()-> new RuntimeException("User Not found"));
        if(!passwordEncoder.matches(loginUserRequest.getPassword(),user.getPassword())) {
            log.error("Invalid UserNmae or Password!");
            throw new RuntimeException("Invalid Credentials");
        }
        return responseMapper(user, "User Login Sucessfull");
    }

    @Override
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(()-> new RuntimeException("No user found by id"));
        return responseMapper(user, "user Found");
        
   }

    @Override
    public UserResponse getUserByName(String name) {
        User user = userRepository.findByName(name).orElseThrow(()-> new RuntimeException("No user found by name"));
        return responseMapper(user, "user found");

    }

    @Override
    public UserResponse getUserByEmail(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(()-> new RuntimeException("No user found by email"));
        return responseMapper(user, "user found");
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                    .stream()
                    .map(user -> responseMapper(user, "Successs"))
                    .collect(Collectors.toList());
    }

    private UserResponse responseMapper(User user, String user_Registerd_Successfully) {
        return UserResponse.builder()
                    .createdAt(user.getCreatedAt())
                    .email(user.getEmail())
                    .id(user.getId())
                    .name(user.getName())
                    .message(user_Registerd_Successfully)
                    .build();
    }
    
}
