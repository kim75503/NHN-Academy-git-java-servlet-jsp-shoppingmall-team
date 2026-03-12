package com.nhnacademy.shoppingmall.cart.service;

import com.nhnacademy.shoppingmall.cart.domain.Cart;
import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import java.util.List;

public interface CartService {
    Cart getCartByUserId(String userId);

    void mergeCart(String userId, List<CartItem> items);

    void syncCart(String userId, List<CartItem> items);
    }