package com.ecommerce.product_service.dto;

import com.ecommerce.product_service.model.Category;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AddProductRequest {

    @NotBlank(message = "Product name cannot be empty")
    String name;

    String description;

    @NotNull(message = "Price cannot be null")
    @Positive(message = "Price must be greater than 0")
    Double price;

    @NotNull(message = "Stock cannot be null")
    @Min(value = 0, message = "Stock cannot be negative")
    Integer stock;

    @NotNull(message = "Category cannot be null")
    Category category;
}
