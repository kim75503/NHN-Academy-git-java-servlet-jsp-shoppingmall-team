package com.nhnacademy.shoppingmall.thread.request.impl;

import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.cart.service.CartService;
import com.nhnacademy.shoppingmall.thread.request.ChannelRequest;
import java.sql.SQLException;
import java.util.List;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class CartSyncRequest extends ChannelRequest {
    private final String userId;
    private final List<CartItem> items;
    private final CartService cartService;

    public CartSyncRequest(String userId, List<CartItem> items, CartService cartService) {
        super();
        this.userId = userId;
        this.items = items;
        this.cartService = cartService;
    }

    @Override
    public void execute() throws SQLException {
        cartService.syncCart(userId, items);
        log.debug("로그아웃 시 장바구니 최종 동기화 완료: {}", userId);
    }
}