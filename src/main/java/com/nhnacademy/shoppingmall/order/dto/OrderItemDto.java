package com.nhnacademy.shoppingmall.order.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class OrderItemDto {
    private final String productName;
    private final String thumbImage;
    private final int unitPrice;
    private final int quantity;
    private final int subTotal;
}