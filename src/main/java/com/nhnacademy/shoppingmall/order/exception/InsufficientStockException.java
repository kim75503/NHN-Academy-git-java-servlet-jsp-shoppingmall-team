package com.nhnacademy.shoppingmall.order.exception;

public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String productName, int currentStock) {
        super(String.format("상품 [%s]의 재고가 부족합니다. (현재 재고: %d개)", productName, currentStock));
    }
}