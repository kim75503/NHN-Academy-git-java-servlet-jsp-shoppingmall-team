package com.nhnacademy.shoppingmall.order.exception;

public class OrderNotFoundException extends RuntimeException{
    public OrderNotFoundException(Long orderId){super(String.format("order not found:"+ orderId));}

    public OrderNotFoundException(String orderNumber){super(String.format("order not found:"+ orderNumber));}

}
