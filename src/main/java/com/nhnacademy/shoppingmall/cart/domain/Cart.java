package com.nhnacademy.shoppingmall.cart.domain;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Cart {

    @NotNull
    @Valid
    private final Map<Integer, CartItem> items = new HashMap<>();

    public Cart() {}

    public boolean exists(int productId) {
        return items.containsKey(productId);
    }

    public void addItem(CartItem item) {
        if (items.containsKey(item.getProductId())) {
            CartItem existingItem = items.get(item.getProductId());
            existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
        } else {
            items.put(item.getProductId(), item);
        }
    }

    public void updateQuantity(int productId, int quantity) {
        if (items.containsKey(productId)) {
            items.get(productId).updateQuantity(quantity);
        }
    }

    public void clear() { items.clear(); }

    public void removeItem(int productId) { items.remove(productId); }

    public CartItem getItem(int productId) { return items.get(productId); }

    public boolean isEmpty() { return items.isEmpty(); }

    public int getSize() { return items.size(); }

    public List<CartItem> getCartItems() { return new ArrayList<>(items.values()); }

    public int getTotalPrice() {
        return items.values().stream()
                .mapToInt(i -> i.getPrice() * i.getQuantity())
                .sum();
    }
}