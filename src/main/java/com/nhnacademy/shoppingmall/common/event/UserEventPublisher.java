package com.nhnacademy.shoppingmall.common.event;

import java.util.ArrayList;
import java.util.List;

public class UserEventPublisher {
    private final List<UserEventListener> listeners = new ArrayList<>();

    public void addListener(UserEventListener listener) {
        listeners.add(listener);
    }

    public void publish(UserEvent event) {
        for (UserEventListener listener : listeners) {
            listener.handle(event);
        }
    }
}