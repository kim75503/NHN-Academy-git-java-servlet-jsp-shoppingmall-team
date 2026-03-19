package com.nhnacademy.shoppingmall.point.listener;

import com.nhnacademy.shoppingmall.common.event.OrderCanceledEvent;
import com.nhnacademy.shoppingmall.common.event.OrderEvent;
import com.nhnacademy.shoppingmall.common.event.OrderEventListener;
import com.nhnacademy.shoppingmall.common.event.OrderPlacedEvent;
import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.point.service.PointService;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import com.nhnacademy.shoppingmall.thread.request.impl.PointChannelRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@RequiredArgsConstructor
@Component
public class OrderPointRewardListener implements OrderEventListener {
    private final PointService pointService;

    @Override
    public int getOrder() {
        return 3;
    }

    @Override
    public void handle(OrderEvent event) {
        Order order = event.getOrder();
        RequestChannel channel = event.getRequestChannel();

        try {
            if (event instanceof OrderPlacedEvent) {
                channel.addRequest(new PointChannelRequest(
                        order.getUserId(), order.getSavedPoint(), "상품구매 적립: " + order.getOrderNumber(), pointService
                ));
            }
            else if (event instanceof OrderCanceledEvent) {
                channel.addRequest(new PointChannelRequest(
                        order.getUserId(), -order.getSavedPoint(), "주문취소 포인트 회수: " + order.getOrderNumber(), pointService
                ));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("포인트 비동기 처리 중 오류 발생: {}", order.getOrderNumber());
        }
    }
}