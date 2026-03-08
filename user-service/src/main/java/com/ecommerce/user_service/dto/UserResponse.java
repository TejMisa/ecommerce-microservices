package com.ecommerce.user_service.dto;

import java.time.LocalDateTime;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level=AccessLevel.PRIVATE)
@Data
@Builder
public class UserResponse {
    Long id;
    String name;
    String email;
    String message;
    LocalDateTime createdAt;
}
