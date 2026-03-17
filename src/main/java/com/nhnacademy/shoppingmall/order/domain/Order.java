package com.nhnacademy.shoppingmall.order.domain;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    private Long orderId;
    private String orderNumber;
    private OrderStatus orderStatus;
    private String userId;
    private Integer totalAmount;
    private Integer savedPoint;
    private LocalDateTime orderedAt;
}
