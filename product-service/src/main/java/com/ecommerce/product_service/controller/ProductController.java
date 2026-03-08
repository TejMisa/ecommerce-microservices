package com.ecommerce.product_service.controller;

import com.ecommerce.product_service.dto.AddProductRequest;
import com.ecommerce.product_service.dto.ProductResponse;
import com.ecommerce.product_service.dto.UpdateProductRequest;
import com.ecommerce.product_service.model.Category;
import com.ecommerce.product_service.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Slf4j
public class ProductController {

    private final ProductService productService;

    // Add Product
    @PostMapping
    public ResponseEntity<ProductResponse> addProduct(
            @Valid @RequestBody AddProductRequest request) {
        log.info("Add product request: {}",
                  request.getName());
        ProductResponse response =
                productService.addProduct(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Get All Products
    @GetMapping
    public ResponseEntity<List<ProductResponse>> 
            getAllProducts() {
        log.info("Get all products request");
        return ResponseEntity.ok(
                productService.getAllProducts());
    }

    // Get Product By ID
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(
            @PathVariable Long id) {
        log.info("Get product by id: {}", id);
        return ResponseEntity.ok(
                productService.getProductById(id));
    }

    // Get Products By Category
    @GetMapping("/category/{category}")
    public ResponseEntity<List<ProductResponse>> 
            getByCategory(
            @PathVariable Category category) {
        log.info("Get products by category: {}",
                  category);
        return ResponseEntity.ok(
                productService
                        .getProductsByCategory(category));
    }

    // Search Products
    @GetMapping("/search")
    public ResponseEntity<List<ProductResponse>> 
            searchProducts(
            @RequestParam String keyword) {
        log.info("Search products: {}", keyword);
        return ResponseEntity.ok(
                productService.searchProducts(keyword));
    }

    // Get Products Under Price
    @GetMapping("/filter/price")
    public ResponseEntity<List<ProductResponse>> 
            getUnderPrice(
            @RequestParam Double maxPrice) {
        log.info("Get products under price: {}",
                  maxPrice);
        return ResponseEntity.ok(
                productService
                        .getProductsUnderPrice(maxPrice));
    }

    // Get In Stock Products
    @GetMapping("/filter/instock")
    public ResponseEntity<List<ProductResponse>> 
            getInStock() {
        log.info("Get in stock products");
        return ResponseEntity.ok(
                productService.getInStockProducts());
    }

    // Update Product
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody 
            UpdateProductRequest request) {
        log.info("Update product id: {}", id);
        return ResponseEntity.ok(
                productService.updateProduct(id, request));
    }

    // Delete Product
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(
            @PathVariable Long id) {
        log.info("Delete product id: {}", id);
        productService.deleteProduct(id);
        return ResponseEntity
                .noContent()
                .build();
    }
}