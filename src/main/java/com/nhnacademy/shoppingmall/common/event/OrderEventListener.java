package com.nhnacademy.shoppingmall.common.event;

public interface OrderEventListener {
    void handle(OrderEvent event);
    default int getOrder() {
        return Integer.MAX_VALUE;
    }
}