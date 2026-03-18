package com.nhnacademy.shoppingmall.cart.service.impl;

import com.nhnacademy.shoppingmall.cart.domain.Cart;
import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.cart.repository.CartRepository;
import com.nhnacademy.shoppingmall.cart.service.CartService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {
    private final CartRepository cartRepository;

    @Override
    @Transactional(readOnly = true)
    public Cart getCartByUserId(String userId) {
        List<CartItem> dbItems = cartRepository.findAllByUserId(userId);
        Cart cart = new Cart();

        for(CartItem item: dbItems) {
            cart.addItem(item);
        }
        return cart;
    }
    @Override
    @Transactional
    public void mergeCart(String userId, List<CartItem> items) {
        if(items == null || items.isEmpty()) return;

        cartRepository.createCartIfNotExists(userId);
        for(CartItem item : items) {
            cartRepository.upsert(userId, item.getProductId(), item.getQuantity());
        }
    }

    @Override
    @Transactional
    public void syncCart(String userId, List<CartItem> items) {
        cartRepository.deleteAll(userId);
        cartRepository.createCartIfNotExists(userId);

        if(items != null) {
            for(CartItem item : items) {
                cartRepository.upsert(userId, item.getProductId(), item.getQuantity());
            }
        }
    }
}
