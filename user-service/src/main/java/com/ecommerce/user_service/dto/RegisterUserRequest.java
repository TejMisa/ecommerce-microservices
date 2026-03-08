package com.ecommerce.user_service.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level=AccessLevel.PRIVATE)
@Data
public class RegisterUserRequest {
    String name;
    String email;
    String password;
}
