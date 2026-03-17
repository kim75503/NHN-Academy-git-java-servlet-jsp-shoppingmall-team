package com.nhnacademy.shoppingmall.order.service;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.order.domain.OrderDetail;
import com.nhnacademy.shoppingmall.order.domain.OrderStatus;
import com.nhnacademy.shoppingmall.order.dto.OrderDetailViewDto;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import java.util.List;

public interface OrderService {
    void placeOrder(Order order, List<OrderDetail> details, RequestChannel requestChannel);
    Page<Order> getOrderList(String userId, OrderStatus orderStatus,  int page, int size);
    Order getOrderByOrderNumber(String orderNumber);
    void cancelOrder(Long orderId, RequestChannel requestChannel);
    Page<Order> getAllOrderList(OrderStatus status, int page, int size);
    void updateOrderStatus(Long orderId, OrderStatus status, RequestChannel requestChannel);
    OrderDetailViewDto getOrderDetail(Long orderId);
    int countTodayOrders();
    long sumTodaySalesAmount();
    List<Order> getRecentOrders(int limit);
}
