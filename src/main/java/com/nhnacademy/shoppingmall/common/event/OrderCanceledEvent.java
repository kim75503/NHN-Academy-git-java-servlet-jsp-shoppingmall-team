package com.nhnacademy.shoppingmall.common.event;

import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.order.domain.OrderDetail;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import java.util.List;
import lombok.Getter;

@Getter
public class OrderCanceledEvent implements OrderEvent{
    private final Order order;
    private final List<OrderDetail> details;
    private final RequestChannel requestChannel;

    public OrderCanceledEvent(Order order, List<OrderDetail> details, RequestChannel requestChannel) {
        this.order = order;
        this.details = details;
        this.requestChannel = requestChannel;
    }
}