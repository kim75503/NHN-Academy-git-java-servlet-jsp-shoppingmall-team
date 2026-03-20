package com.nhnacademy.shoppingmall.product.listener;

import com.nhnacademy.shoppingmall.common.event.OrderCanceledEvent;
import com.nhnacademy.shoppingmall.common.event.OrderEvent;
import com.nhnacademy.shoppingmall.common.event.OrderEventListener;
import com.nhnacademy.shoppingmall.common.event.OrderPlacedEvent;
import com.nhnacademy.shoppingmall.order.domain.OrderDetail;
import com.nhnacademy.shoppingmall.product.domain.Product;
import com.nhnacademy.shoppingmall.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class OrderStockListener implements OrderEventListener {
    private final ProductService productService;

    @Override
    public int getOrder() {
        return 1;
    }

    @Override
    @Transactional
    public void handle(OrderEvent event) {

        if (event instanceof OrderPlacedEvent) {
            OrderPlacedEvent placedEvent = (OrderPlacedEvent) event;
            for (OrderDetail detail : placedEvent.getDetails()) {
                Product product = productService.getProduct(detail.getProductId());
                productService.updateProductStock(product.getProductId(), product.getProductStock() - detail.getQuantity());
            }
        }
        else if (event instanceof OrderCanceledEvent) {
            OrderCanceledEvent canceledEvent = (OrderCanceledEvent) event;
            for (OrderDetail detail : canceledEvent.getDetails()) {
                Product product = productService.getProduct(detail.getProductId());
                productService.updateProductStock(product.getProductId(), product.getProductStock() + detail.getQuantity());
            }
        }
    }
}