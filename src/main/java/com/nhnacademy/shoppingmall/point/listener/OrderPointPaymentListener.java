package com.nhnacademy.shoppingmall.point.listener;

import com.nhnacademy.shoppingmall.common.event.OrderCanceledEvent;
import com.nhnacademy.shoppingmall.common.event.OrderEvent;
import com.nhnacademy.shoppingmall.common.event.OrderEventListener;
import com.nhnacademy.shoppingmall.common.event.OrderPlacedEvent;
import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.point.service.PointService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@RequiredArgsConstructor
@Component
public class OrderPointPaymentListener implements OrderEventListener {
    private final PointService pointService;

    @Override
    public void handle(OrderEvent event) {
        Order order = event.getOrder();

        if (event instanceof OrderPlacedEvent) {
            pointService.addPoint(
                    order.getUserId(),
                    -order.getTotalAmount(),
                    "상품구매 결제: " + order.getOrderNumber()
            );
            log.info("포인트 결제 완료: 사용자={}, 금액={}", order.getUserId(), order.getTotalAmount());
        }

        else if (event instanceof OrderCanceledEvent) {
            pointService.addPoint(
                    order.getUserId(),
                    order.getTotalAmount(),
                    "주문취소 환불: " + order.getOrderNumber()
            );
            log.info("포인트 환불 완료: 사용자={}, 금액={}", order.getUserId(), order.getTotalAmount());
        }
    }
}