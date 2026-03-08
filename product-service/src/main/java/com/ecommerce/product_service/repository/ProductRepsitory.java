package com.ecommerce.product_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.product_service.model.Product;
import com.ecommerce.product_service.model.Category;

@Repository
public interface  ProductRepsitory extends JpaRepository<Product, Long>{
    List<Product> findByCategory(Category category);

    // Get all products under a price
    List<Product> findByPriceLessThanEqual(Double price);

    // Get all products by name containing keyword
    List<Product> findByNameContainingIgnoreCase(String keyword);

    // Check if product exists by name
    Boolean existsByName(String name);

    // Get all products with stock greater than 0
    List<Product> findByStockGreaterThan(Integer stock);

}
