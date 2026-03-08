package com.ecommerce.product_service.service;

import java.util.List;

import com.ecommerce.product_service.dto.AddProductRequest;
import com.ecommerce.product_service.dto.ProductResponse;
import com.ecommerce.product_service.dto.UpdateProductRequest;
import com.ecommerce.product_service.model.Category;

public interface  ProductService {
       // Add new product
    ProductResponse addProduct(AddProductRequest request);

    // Get all products
    List<ProductResponse> getAllProducts();

    // Get product by ID
    ProductResponse getProductById(Long id);

    // Get products by category
    List<ProductResponse> getProductsByCategory(
            Category category);

    // Search products by name keyword
    List<ProductResponse> searchProducts(String keyword);

    // Get products under price
    List<ProductResponse> getProductsUnderPrice(
            Double price);

    // Get in stock products only
    List<ProductResponse> getInStockProducts();

    // Update product
    ProductResponse updateProduct(Long id,
            UpdateProductRequest request);

    // Delete product
    void deleteProduct(Long id);
}

