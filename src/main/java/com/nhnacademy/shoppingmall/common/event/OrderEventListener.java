package com.nhnacademy.shoppingmall.common.event;

public interface OrderEventListener {
    void handle(OrderEvent event);
}