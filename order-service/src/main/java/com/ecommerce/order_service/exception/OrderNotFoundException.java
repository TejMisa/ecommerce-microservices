package com.ecommerce.order_service.exception;

public class OrderNotFoundException extends RuntimeException {
    
    public OrderNotFoundException(String message){
        super(message);
    }
    public OrderNotFoundException(Long id){
        super("Order Not Found id: {}"+ id);
    }

}
