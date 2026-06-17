package com.orderflow.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class Cart {
    private Long userId;
    private List<CartItem> items = new ArrayList<>();

    public CartItem addItem(CartItem item) {

        if (item == null) {
            throw new IllegalArgumentException("CartItem  = null");
        }
        Optional<CartItem> existingItem = findItemByProductId(item.getProduct().getId());
        if (existingItem.isPresent()) {
            existingItem.get().setCount(item.getCount() + existingItem.get().getCount());
            return existingItem.get();
        }
        items.add(item);

        return item;
    }

    public boolean removeItem(Long productId) {
        if (productId == null || productId <= 0) {
            throw new IllegalArgumentException("ID равен null или ID <=0");
        }
        return items.removeIf(i -> Objects.equals(i.getProduct().getId(), productId));
    }

        public boolean removeAllItems(){
            if (items.isEmpty()) {
                return false;
            }
            items.clear();
            return true;
        }

    public List<CartItem> getItems() {
        return List.copyOf(items);
    }

    private Optional<CartItem> findItemByProductId(Long productId) {
        return items.stream().filter(item -> Objects.equals(item.getProduct().getId(), productId)).findFirst();
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getUserId() {
        return userId;
    }

}