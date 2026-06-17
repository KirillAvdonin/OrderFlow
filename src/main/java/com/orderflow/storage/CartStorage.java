package com.orderflow.storage;

import com.orderflow.entity.Cart;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class CartStorage {
    private final Map<Long, Cart> carts = new HashMap<>();

    public CartStorage() {
    }

    public void save(Cart cart) {
        carts.put(cart.getUserId(), cart);
    }

    public Optional<Cart> findByUserId(Long userId) {
        return Optional.ofNullable(carts.get(userId));
    }
}
