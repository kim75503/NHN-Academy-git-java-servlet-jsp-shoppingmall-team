package com.nhnacademy.shoppingmall.common.event;

import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.order.domain.OrderDetail;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class OrderPlacedEvent implements OrderEvent{
    private final Order order;
    private final List<OrderDetail> details;
    private final RequestChannel requestChannel;
}