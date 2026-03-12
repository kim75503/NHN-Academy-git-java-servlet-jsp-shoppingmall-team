package com.nhnacademy.shoppingmall.cart.repository;

import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import java.util.List;

public interface CartRepository {
    void createCartIfNotExists(String userId);

    void upsert(String userId, int productId, int quantity);

    void delete(String userId, int productId);

    void deleteAll(String userId);

    List<CartItem> findAllByUserId(String userId);

    void updateQuantity(String userId, int productId, int quantity);
}