package com.nhnacademy.shoppingmall.order.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderDetail {
    private Long detailId;
    private Long orderId;
    private Integer productId;
    private Integer quantity;
    private Integer unitPrice;

    // view용 필드
    private String productName;
}