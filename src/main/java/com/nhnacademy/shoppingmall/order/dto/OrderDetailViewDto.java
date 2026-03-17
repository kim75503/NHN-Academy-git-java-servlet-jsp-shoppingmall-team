package com.nhnacademy.shoppingmall.order.dto;

import com.nhnacademy.shoppingmall.order.domain.Order;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class OrderDetailViewDto {
    private final Order order;
    private final List<OrderItemDto> orderItems;
}