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
import java.util.Objects;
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
        validateOrder(order);
        validateOrderDetails(details);
        validateRequestChannel(requestChannel);

        int rewardPoint = (int) (order.getTotalAmount() * 0.1);
        order.setSavedPoint(rewardPoint);

        orderRepository.save(order);

        for (OrderDetail detail : details) {
            detail.setOrderId(order.getOrderId());
            orderDetailRepository.save(detail);
        }

        publisher.publish(new OrderPlacedEvent(order, details, requestChannel));
    }

    @Transactional
    @Override
    public void cancelOrder(Long orderId, RequestChannel requestChannel) {
        validateOrderId(orderId);
        validateRequestChannel(requestChannel);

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
        validatePage(page, size);
        return orderRepository.findAll(status, page, size);
    }

    @Transactional
    @Override
    public void updateOrderStatus(Long orderId, OrderStatus status, RequestChannel requestChannel) {
        validateOrderId(orderId);
        if (Objects.isNull(status)) {
            throw new IllegalArgumentException("주문 상태는 필수입니다.");
        }
        validateRequestChannel(requestChannel);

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
        validateOrderId(orderId);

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
        if (limit < 1) throw new IllegalArgumentException("limit은 1 이상이어야 합니다.");
        return orderRepository.getRecentOrders(limit);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<Order> getOrderList(String userId, OrderStatus status, int page, int size) {
        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException("사용자 ID는 필수입니다.");
        }
        validatePage(page, size);
        return orderRepository.findAllByUserId(userId, status, page, size);
    }

    @Transactional(readOnly = true)
    @Override
    public Order getOrderByOrderNumber(String orderNumber) {
        if (orderNumber == null || orderNumber.isBlank()) {
            throw new IllegalArgumentException("주문번호는 필수입니다.");
        }
        return orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new OrderNotFoundException(orderNumber));
    }

    private void validateOrderId(Long orderId) {
        if (Objects.isNull(orderId) || orderId < 1) {
            throw new IllegalArgumentException("유효하지 않은 주문 ID입니다.");
        }
    }

    private void validateOrder(Order order) {
        if (Objects.isNull(order)) {
            throw new IllegalArgumentException("주문 정보는 필수입니다.");
        }
        if (order.getUserId() == null || order.getUserId().isBlank()) {
            throw new IllegalArgumentException("주문자 ID는 필수입니다.");
        }
        if (order.getTotalAmount() < 0) {
            throw new IllegalArgumentException("주문 금액은 0 이상이어야 합니다.");
        }
    }

    private void validateOrderDetails(List<OrderDetail> details) {
        if (details == null || details.isEmpty()) {
            throw new IllegalArgumentException("주문 상품이 없습니다.");
        }
        for (OrderDetail detail : details) {
            if (detail.getQuantity() < 1) {
                throw new IllegalArgumentException("주문 수량은 1 이상이어야 합니다.");
            }
            if (detail.getUnitPrice() < 0) {
                throw new IllegalArgumentException("상품 가격은 0 이상이어야 합니다.");
            }
        }
    }

    private void validateRequestChannel(RequestChannel requestChannel) {
        if (Objects.isNull(requestChannel)) {
            throw new IllegalArgumentException("RequestChannel은 필수입니다.");
        }
    }

    private void validatePage(int page, int size) {
        if (page < 1) throw new IllegalArgumentException("페이지는 1 이상이어야 합니다.");
        if (size < 1) throw new IllegalArgumentException("페이지 크기는 1 이상이어야 합니다.");
    }
}