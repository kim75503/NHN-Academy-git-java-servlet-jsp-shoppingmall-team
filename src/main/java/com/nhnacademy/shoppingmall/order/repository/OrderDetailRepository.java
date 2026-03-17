package com.nhnacademy.shoppingmall.order.repository;

import com.nhnacademy.shoppingmall.order.domain.OrderDetail;
import java.util.List;

public interface OrderDetailRepository {
    int save(OrderDetail orderDetail);
    List<OrderDetail> findAllByOrderId(Long orderId);
}