package com.nhnacademy.shoppingmall.order.domain;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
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

    @NotBlank(message = "주문번호는 필수입니다.")
    private String orderNumber;

    @NotNull(message = "주문 상태는 필수입니다.")
    private OrderStatus orderStatus;

    @NotBlank(message = "주문자 ID는 필수입니다.")
    private String userId;

    @Min(value = 0, message = "주문 금액은 0 이상이어야 합니다.")
    private Integer totalAmount;

    @Min(value = 0, message = "적립 포인트는 0 이상이어야 합니다.")
    private Integer savedPoint;

    @NotNull(message = "주문 일시는 필수입니다.")
    @PastOrPresent(message = "주문 일시는 현재 또는 과거여야 합니다.")
    private LocalDateTime orderedAt;
}