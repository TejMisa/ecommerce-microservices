package com.ecommerce.order_service.dto;

import com.ecommerce.order_service.model.OrderStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UpdateOrderRequest {

    @NotNull(message = "Status cannot be null")
    OrderStatus status;
}