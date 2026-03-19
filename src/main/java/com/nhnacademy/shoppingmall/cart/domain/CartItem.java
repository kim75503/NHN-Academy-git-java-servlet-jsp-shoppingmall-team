package com.nhnacademy.shoppingmall.cart.domain;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartItem {

    @Positive(message = "상품 ID는 양수여야 합니다.")
    private final int productId;

    @NotBlank(message = "상품명은 필수입니다.")
    private final String productName;

    @Min(value = 0, message = "가격은 0 이상이어야 합니다.")
    private final int price;

    @Min(value = 1, message = "수량은 1개 이상이어야 합니다.")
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