package com.orderflow.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class Cart {
    private Long userId;
    private final List<CartItem> items = new ArrayList<>();

    public CartItem addItem(CartItem item) {
        if (item == null) {
            throw new IllegalArgumentException("CartItem cannot be null");
        }
        Optional<CartItem> existing = findItemByProductId(item.getProduct().getId());
        if (existing.isPresent()) {
            CartItem found = existing.get();
            found.setCount(found.getCount() + item.getCount());
            return found;
        }
        items.add(item);
        return item;
    }

    public boolean removeItem(Long productId) {
        if (productId == null || productId <= 0) {
            throw new IllegalArgumentException("Invalid product ID");
        }
        return items.removeIf(item -> Objects.equals(item.getProduct().getId(), productId));
    }

    public boolean clear() {
        if (items.isEmpty()) {
            return false;
        }
        items.clear();
        return true;
    }

    public List<CartItem> getItems() {
        return List.copyOf(items);
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    private Optional<CartItem> findItemByProductId(Long productId) {
        return items.stream()
                .filter(item -> Objects.equals(item.getProduct().getId(), productId))
                .findFirst();
    }
}