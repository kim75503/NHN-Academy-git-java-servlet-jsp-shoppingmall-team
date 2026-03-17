package com.nhnacademy.shoppingmall.order.repository;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.order.domain.OrderStatus;
import com.nhnacademy.shoppingmall.order.dto.CheckoutItemDto;
import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    int save(Order order);
    Optional<Order> findById(Long orderId);
    Page<Order> findAllByUserId(String userId, OrderStatus status, int page, int pageSize);
    Page<Order> findAll(OrderStatus status, int page, int pageSize);
    int updateStatus(Long orderId, String status);
    List<CheckoutItemDto> getCheckoutItems(List<Integer> productIds);
    Optional<Order> findByOrderNumber(String orderNumber);
    int countTodayOrders();
    long sumTodaySalesAmount();
    List<Order> getRecentOrders(int limit);
}
