package com.nhnacademy.shoppingmall.thread.request.impl;

import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.cart.service.CartService;
import com.nhnacademy.shoppingmall.thread.request.ChannelRequest;
import java.sql.SQLException;
import java.util.List;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class CartMergeRequest extends ChannelRequest {
    private final String userId;
    private final List<CartItem> items;
    private final CartService cartService;

    public CartMergeRequest(String userId, List<CartItem> items, CartService cartService) {
        super();
        this.userId = userId;
        this.items = items;
        this.cartService = cartService;
    }

    @Override
    public void execute() throws SQLException {
        cartService.mergeCart(userId, items);

        log.debug("비동기 장바구니 병합 완료: {}", userId);
    }
}