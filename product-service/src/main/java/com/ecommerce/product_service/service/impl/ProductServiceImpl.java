package com.ecommerce.product_service.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ecommerce.product_service.dto.AddProductRequest;
import com.ecommerce.product_service.dto.ProductResponse;
import com.ecommerce.product_service.dto.UpdateProductRequest;
import com.ecommerce.product_service.exception.ProductNotFoundException;
import com.ecommerce.product_service.model.Category;
import com.ecommerce.product_service.model.Product;
import com.ecommerce.product_service.repository.ProductRepsitory;
import com.ecommerce.product_service.service.ProductService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j

public class ProductServiceImpl implements ProductService{
    private final ProductRepsitory productServiceRepo;


    @Override
public ProductResponse addProduct(
        AddProductRequest request) {

    if(productServiceRepo.existsByName(
            request.getName())) {
        log.error("Product already exists: {}",
                   request.getName());
        throw new RuntimeException(
                "Product already exists: " 
                + request.getName());
    }

    Product product = Product.builder()
            .name(request.getName())
            .description(request.getDescription())
            .category(request.getCategory())
            .price(request.getPrice())
            .stock(request.getStock())
            .build();

    Product savedProduct = 
            productServiceRepo.save(product);
    log.info("Product saved: {}", 
              savedProduct.getName());

    return responseMapper(savedProduct, 
                         "Product added successfully");
}

private ProductResponse responseMapper(
        Product product, String message) {
    return ProductResponse.builder()
            .id(product.getId())
            .name(product.getName())
            .description(product.getDescription())
            .category(product.getCategory())
            .price(product.getPrice())
            .stock(product.getStock())
            .createdAt(product.getCreatedAt())
            .updatedAt(product.getUpdatedAt())
            .message(message)
            .build();
}

    @Override
    public List<ProductResponse> getAllProducts() {
        return productServiceRepo.findAll().stream().map(product -> responseMapper(product, "fetched")).collect(Collectors.toList());

    }

    @Override
    public ProductResponse getProductById(Long id) {
        Product product = productServiceRepo
            .findById(id)
            .orElseThrow(() ->
                    new ProductNotFoundException(id));

        return responseMapper(product,
                         "Product fetched successfully");
    }

    @Override
    public List<ProductResponse> getProductsByCategory(Category category) {
        log.info("Fetching products by category: {}",
                  category);
        return productServiceRepo
                .findByCategory(category)
                .stream()
                .map(product -> responseMapper(
                        product, "Success"))
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductResponse> searchProducts(String keyword) {
        log.info("Fetching products by keyword: {}",
                  keyword);
        return productServiceRepo
                .findByNameContainingIgnoreCase(keyword)
                .stream()
                .map(product -> responseMapper(
                        product, "Success"))
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductResponse> getProductsUnderPrice(Double price) {
        log.info("Fetching products by price: {}",
                  price);
        return productServiceRepo
                .findByPriceLessThanEqual(price)
                .stream()
                .map(product -> responseMapper(
                        product, "Success"))
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductResponse> getInStockProducts() 
    {log.info("Fetching products are in stock: {}");
        return productServiceRepo
                .findByStockGreaterThan(0)
                .stream()
                .map(product -> responseMapper(
                        product, "Success"))
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponse updateProduct(Long id, UpdateProductRequest request) {
                log.info("Updating product id: {}", id);

        Product product = productServiceRepo
                .findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(id));

        if(request.getName() != null) {
            product.setName(request.getName());
        }
        if(request.getDescription() != null) {
            product.setDescription(
                    request.getDescription());
        }
        if(request.getPrice() != null) {
            product.setPrice(request.getPrice());
        }
        if(request.getStock() != null) {
            product.setStock(request.getStock());
        }
        if(request.getCategory() != null) {
            product.setCategory(request.getCategory());
        }

        Product updated = productServiceRepo.save(product);
        log.info("Product updated: {}", updated.getName());

        return responseMapper(updated, 
                             "Product updated successfully");
    }

    @Override
    public void deleteProduct(Long id) {
       log.info("Deleting product id: {}", id);

        // Check if exists first
        Product product = productServiceRepo
                .findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(id));

        productServiceRepo.delete(product);
        log.info("Product deleted id: {}", id);
    }
    
}
