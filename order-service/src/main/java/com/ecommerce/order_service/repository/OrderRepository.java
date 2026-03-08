package com.ecommerce.order_service.repository;


import com.ecommerce.order_service.model.Order;
import com.ecommerce.order_service.model.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository 
        extends JpaRepository<Order, Long> {

    List<Order> findByUserId(Long userId);

    List<Order> findByProductId(Long productId);

    List<Order> findByStatus(OrderStatus status);

    List<Order> findByUserIdAndStatus(
            Long userId, OrderStatus status);
}
