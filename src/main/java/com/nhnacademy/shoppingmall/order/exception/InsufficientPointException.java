package com.nhnacademy.shoppingmall.order.exception;

public class InsufficientPointException extends RuntimeException {
    public InsufficientPointException(int currentPoint, int requiredPoint) {
        super(String.format("포인트가 부족합니다. (현재: %dP, 필요: %dP)", currentPoint, requiredPoint));
    }
}