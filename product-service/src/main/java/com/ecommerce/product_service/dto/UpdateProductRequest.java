package com.ecommerce.product_service.dto;


import com.ecommerce.product_service.model.Category;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UpdateProductRequest {
    
    String name;

    String description;

    @Positive(message = "Price must be greater than 0")
    Double price;

    @Min(value = 0, message = "Stock cannot be negative")
    Integer stock;

    Category category;
}
