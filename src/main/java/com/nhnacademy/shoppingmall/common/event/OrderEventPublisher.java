package com.nhnacademy.shoppingmall.common.event;

import java.util.ArrayList;
import java.util.List;

public class OrderEventPublisher {
    private final List<OrderEventListener> listeners = new ArrayList<>();

    public void addListener(OrderEventListener listener) {
        listeners.add(listener);
    }

    public void publish(OrderEvent event) {
        for (OrderEventListener listener : listeners) {
            listener.handle(event);
        }
    }
}