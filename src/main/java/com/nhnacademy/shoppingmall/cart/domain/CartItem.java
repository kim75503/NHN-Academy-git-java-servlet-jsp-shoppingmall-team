package com.nhnacademy.shoppingmall.cart.domain;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartItem {
    private final int productId;
    private final String productName;
    private final int price;
    private int quantity;

    public CartItem(int productId, String productName, int price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public void updateQuantity(int newQuantity) {
        if (newQuantity < 1) {
            throw new IllegalArgumentException("수량은 1개 이상이어야 합니다.");
        }
        this.quantity = newQuantity;
    }
}