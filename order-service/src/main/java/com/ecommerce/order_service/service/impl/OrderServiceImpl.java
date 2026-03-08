package com.ecommerce.order_service.service.impl;

import com.ecommerce.order_service.client.ProductServiceClient;
import com.ecommerce.order_service.client.UserServiceClient;
import com.ecommerce.order_service.dto.OrderResponse;
import com.ecommerce.order_service.dto.PlaceOrderRequest;
import com.ecommerce.order_service.dto.ProductResponse;
import com.ecommerce.order_service.dto.UpdateOrderRequest;
import com.ecommerce.order_service.dto.UserResponse;
import com.ecommerce.order_service.exception.OrderNotFoundException;
import com.ecommerce.order_service.model.Order;
import com.ecommerce.order_service.model.OrderStatus;
import com.ecommerce.order_service.repository.OrderRepository;
import com.ecommerce.order_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserServiceClient userServiceClient;
    private final ProductServiceClient productServiceClient;

    @Override
    public OrderResponse placeOrder(
            PlaceOrderRequest request) {

        log.info("Placing order for user: {}",
                  request.getUserId());

        // Step 1 — Validate user exists
        UserResponse user = userServiceClient
                .getUserById(request.getUserId());
        log.info("User validated: {}", user.getName());

        // Step 2 — Validate product exists
        ProductResponse product = productServiceClient
                .getProductById(request.getProductId());
        log.info("Product validated: {}",
                  product.getName());

        // Step 3 — Check stock
        if(product.getStock() < request.getQuantity()) {
            log.error("Insufficient stock for product: {}",
                       product.getName());
            throw new RuntimeException(
                "Insufficient stock. Available: "
                + product.getStock()
                + " Requested: "
                + request.getQuantity());
        }

        // Step 4 — Calculate total price
        Double totalPrice = product.getPrice()
                          * request.getQuantity();

        // Step 5 — Create order
        Order order = Order.builder()
                .userId(request.getUserId())
                .productId(request.getProductId())
                .quantity(request.getQuantity())
                .totalPrice(totalPrice)
                .build();

        Order savedOrder = orderRepository.save(order);
        log.info("Order placed successfully: {}",
                  savedOrder.getId());

        return responseMapper(savedOrder,
                user.getName(),
                product.getName(),
                "Order placed successfully");
    }

    @Override
    public OrderResponse getOrderById(Long id) {
        log.info("Fetching order by id: {}", id);

        Order order = orderRepository
                .findById(id)
                .orElseThrow(() ->
                        new OrderNotFoundException(id));

        UserResponse user = userServiceClient
                .getUserById(order.getUserId());

        ProductResponse product = productServiceClient
                .getProductById(order.getProductId());

        return responseMapper(order,
                user.getName(),
                product.getName(),
                "Order fetched successfully");
    }

    @Override
    public List<OrderResponse> getAllOrders() {
        log.info("Fetching all orders");
        return orderRepository.findAll()
                .stream()
                .map(order -> {
                    UserResponse user =
                            userServiceClient
                            .getUserById(order.getUserId());
                    ProductResponse product =
                            productServiceClient
                            .getProductById(
                                    order.getProductId());
                    return responseMapper(order,
                            user.getName(),
                            product.getName(),
                            "Success");
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderResponse> getOrdersByUser(
            Long userId) {
        log.info("Fetching orders for user: {}", userId);

        // Validate user exists
        UserResponse user = userServiceClient
                .getUserById(userId);

        return orderRepository.findByUserId(userId)
                .stream()
                .map(order -> {
                    ProductResponse product =
                            productServiceClient
                            .getProductById(
                                    order.getProductId());
                    return responseMapper(order,
                            user.getName(),
                            product.getName(),
                            "Success");
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderResponse> getOrdersByStatus(
            OrderStatus status) {
        log.info("Fetching orders by status: {}", status);
        return orderRepository.findByStatus(status)
                .stream()
                .map(order -> {
                    UserResponse user =
                            userServiceClient
                            .getUserById(order.getUserId());
                    ProductResponse product =
                            productServiceClient
                            .getProductById(
                                    order.getProductId());
                    return responseMapper(order,
                            user.getName(),
                            product.getName(),
                            "Success");
                })
                .collect(Collectors.toList());
    }

    @Override
    public OrderResponse updateOrderStatus(
            Long id, UpdateOrderRequest request) {
        log.info("Updating order status: {}", id);

        Order order = orderRepository
                .findById(id)
                .orElseThrow(() ->
                        new OrderNotFoundException(id));

        // Cannot update cancelled order
        if(order.getStatus() == OrderStatus.CANCELLED) {
            throw new RuntimeException(
                "Cannot update cancelled order");
        }

        order.setStatus(request.getStatus());
        Order updated = orderRepository.save(order);

        UserResponse user = userServiceClient
                .getUserById(updated.getUserId());
        ProductResponse product = productServiceClient
                .getProductById(updated.getProductId());

        return responseMapper(updated,
                user.getName(),
                product.getName(),
                "Order status updated successfully");
    }

    @Override
    public OrderResponse cancelOrder(Long id) {
        log.info("Cancelling order: {}", id);

        Order order = orderRepository
                .findById(id)
                .orElseThrow(() ->
                        new OrderNotFoundException(id));

        // Already cancelled
        if(order.getStatus() == OrderStatus.CANCELLED) {
            throw new RuntimeException(
                "Order already cancelled");
        }

        // Cannot cancel delivered order
        if(order.getStatus() == OrderStatus.DELIVERED) {
            throw new RuntimeException(
                "Cannot cancel delivered order");
        }

        order.setStatus(OrderStatus.CANCELLED);
        Order cancelled = orderRepository.save(order);

        UserResponse user = userServiceClient
                .getUserById(cancelled.getUserId());
        ProductResponse product = productServiceClient
                .getProductById(cancelled.getProductId());

        return responseMapper(cancelled,
                user.getName(),
                product.getName(),
                "Order cancelled successfully");
    }

    // Response Mapper
    private OrderResponse responseMapper(
            Order order,
            String userName,
            String productName,
            String message) {
        return OrderResponse.builder()
                .id(order.getId())
                .userId(order.getUserId())
                .userName(userName)
                .productId(order.getProductId())
                .productName(productName)
                .quantity(order.getQuantity())
                .totalPrice(order.getTotalPrice())
                .status(order.getStatus())
                .createdAt(order.getCreatedAt())
                .updatedAt(order.getUpdatedAt())
                .message(message)
                .build();
    }
}