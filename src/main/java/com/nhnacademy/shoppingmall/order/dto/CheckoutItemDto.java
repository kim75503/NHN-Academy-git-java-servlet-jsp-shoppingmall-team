package com.nhnacademy.shoppingmall.order.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CheckoutItemDto {
    private final Integer productId;
    private final String productName;
    private final Integer unitPrice;
    private final Integer quantity;
    private final String thumbImage;

    public int getSubTotal() {
        return unitPrice * quantity;
    }
}