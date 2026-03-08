package com.ecommerce.order_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.order_service.dto.OrderResponse;
import com.ecommerce.order_service.dto.PlaceOrderRequest;
import com.ecommerce.order_service.dto.UpdateOrderRequest;
import com.ecommerce.order_service.model.OrderStatus;
import com.ecommerce.order_service.service.OrderService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Slf4j
public class OrderController {

    private final OrderService orderService;

    // Place Order
    @PostMapping
    public ResponseEntity<OrderResponse> placeOrder(
            @Valid @RequestBody
            PlaceOrderRequest request) {
        log.info("Place order request for user: {}",
                  request.getUserId());
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(orderService.placeOrder(request));
    }

    // Get Order By ID
    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrderById(
            @PathVariable Long id) {
        log.info("Get order by id: {}", id);
        return ResponseEntity.ok(
                orderService.getOrderById(id));
    }

    // Get All Orders
    @GetMapping
    public ResponseEntity<List<OrderResponse>>
            getAllOrders() {
        log.info("Get all orders");
        return ResponseEntity.ok(
                orderService.getAllOrders());
    }

    // Get Orders By User
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderResponse>>
            getOrdersByUser(
            @PathVariable Long userId) {
        log.info("Get orders for user: {}", userId);
        return ResponseEntity.ok(
                orderService.getOrdersByUser(userId));
    }

    // Get Orders By Status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<OrderResponse>>
            getOrdersByStatus(
            @PathVariable OrderStatus status) {
        log.info("Get orders by status: {}", status);
        return ResponseEntity.ok(
                orderService.getOrdersByStatus(status));
    }

    // Update Order Status
    @PutMapping("/{id}/status")
    public ResponseEntity<OrderResponse>
            updateOrderStatus(
            @PathVariable Long id,
            @Valid @RequestBody
            UpdateOrderRequest request) {
        log.info("Update order status: {}", id);
        return ResponseEntity.ok(
                orderService.updateOrderStatus(
                        id, request));
    }

    // Cancel Order
    @PutMapping("/{id}/cancel")
    public ResponseEntity<OrderResponse> cancelOrder(
            @PathVariable Long id) {
        log.info("Cancel order: {}", id);
        return ResponseEntity.ok(
                orderService.cancelOrder(id));
    }
}