package com.nhnacademy.shoppingmall.common.event;

import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;

public interface OrderEvent {
    Order getOrder();
    RequestChannel getRequestChannel();
}