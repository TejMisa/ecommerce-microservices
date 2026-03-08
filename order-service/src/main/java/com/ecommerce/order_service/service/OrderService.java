package com.ecommerce.order_service.service;

import com.ecommerce.order_service.dto.OrderResponse;
import com.ecommerce.order_service.dto.PlaceOrderRequest;
import com.ecommerce.order_service.dto.UpdateOrderRequest;
import com.ecommerce.order_service.model.OrderStatus;
import java.util.List;

public interface OrderService {

    OrderResponse placeOrder(PlaceOrderRequest request);

    OrderResponse getOrderById(Long id);

    List<OrderResponse> getAllOrders();

    List<OrderResponse> getOrdersByUser(Long userId);

    List<OrderResponse> getOrdersByStatus(
            OrderStatus status);

    OrderResponse updateOrderStatus(
            Long id, UpdateOrderRequest request);

    OrderResponse cancelOrder(Long id);
}
