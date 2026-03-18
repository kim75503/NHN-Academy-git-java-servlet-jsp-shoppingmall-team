package com.nhnacademy.shoppingmall.order.service.impl;

import com.nhnacademy.shoppingmall.common.event.OrderCanceledEvent;
import com.nhnacademy.shoppingmall.common.event.OrderEventPublisher;
import com.nhnacademy.shoppingmall.common.event.OrderPlacedEvent;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.order.domain.OrderDetail;
import com.nhnacademy.shoppingmall.order.domain.OrderStatus;
import com.nhnacademy.shoppingmall.order.dto.OrderDetailViewDto;
import com.nhnacademy.shoppingmall.order.dto.OrderItemDto;
import com.nhnacademy.shoppingmall.order.exception.OrderNotFoundException;
import com.nhnacademy.shoppingmall.order.repository.OrderDetailRepository;
import com.nhnacademy.shoppingmall.order.repository.OrderRepository;
import com.nhnacademy.shoppingmall.order.service.OrderService;
import com.nhnacademy.shoppingmall.product.domain.Product;
import com.nhnacademy.shoppingmall.product.service.ProductService;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@RequiredArgsConstructor
@Service
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;
    private final ProductService productService;
    private final OrderEventPublisher publisher;

    @Transactional
    @Override
    public void placeOrder(Order order, List<OrderDetail> details, RequestChannel requestChannel) {
        int rewardPoint = (int) (order.getTotalAmount() * 0.1);
        order.setSavedPoint(rewardPoint);

        orderRepository.save(order);

        for(OrderDetail detail : details) {
            detail.setOrderId(order.getOrderId());
            orderDetailRepository.save(detail);
        }

        publisher.publish(new OrderPlacedEvent(order, details, requestChannel));
    }

    @Transactional
    @Override
    public void cancelOrder(Long orderId, RequestChannel requestChannel) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        if (!order.getOrderStatus().isCancelable()) {
            throw new IllegalStateException("취소 가능한 상태가 아닙니다.");
        }

        List<OrderDetail> details = orderDetailRepository.findAllByOrderId(orderId);

        orderRepository.updateStatus(orderId, OrderStatus.CANCELED.name());

        publisher.publish(new OrderCanceledEvent(order, details, requestChannel));
    }

    @Transactional(readOnly = true)
    @Override
    public Page<Order> getAllOrderList(OrderStatus status, int page, int size) {
        return orderRepository.findAll(status, page, size);
    }

    @Transactional
    @Override
    public void updateOrderStatus(Long orderId, OrderStatus status, RequestChannel requestChannel) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(String.valueOf(orderId)));
        List<OrderDetail> details = orderDetailRepository.findAllByOrderId(orderId);

        orderRepository.updateStatus(orderId, status.name());

        if (status == OrderStatus.CANCELED) {
            publisher.publish(new OrderCanceledEvent(order, details, requestChannel));
        }
    }

    @Transactional(readOnly = true)
    @Override
    public OrderDetailViewDto getOrderDetail(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        List<OrderDetail> details = orderDetailRepository.findAllByOrderId(orderId);

        List<OrderItemDto> items = details.stream().map(detail -> {
            Product product = productService.getProduct(detail.getProductId());
            return new OrderItemDto(
                    product.getProductName(),
                    product.getThumbImage(),
                    detail.getUnitPrice(),
                    detail.getQuantity(),
                    detail.getUnitPrice() * detail.getQuantity()
            );
        }).collect(Collectors.toList());

        return new OrderDetailViewDto(order, items);
    }

    @Transactional(readOnly = true)
    @Override
    public int countTodayOrders() {
        return orderRepository.countTodayOrders();
    }

    @Transactional(readOnly = true)
    @Override
    public long sumTodaySalesAmount() {
        return orderRepository.sumTodaySalesAmount();
    }

    @Transactional(readOnly = true)
    @Override
    public List<Order> getRecentOrders(int limit) {
        return orderRepository.getRecentOrders(limit);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<Order> getOrderList(String userId, OrderStatus status, int page, int size) {
        return orderRepository.findAllByUserId(userId, status, page, size);
    }

    @Transactional(readOnly = true)
    @Override
    public Order getOrderByOrderNumber(String orderNumber) {
        return orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new OrderNotFoundException(orderNumber));
    }
}