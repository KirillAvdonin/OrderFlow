package com.orderflow.service;

import com.orderflow.entity.Cart;
import com.orderflow.entity.Order;
import com.orderflow.entity.OrderItem;
import com.orderflow.storage.CartStorage;
import com.orderflow.storage.OrderStorage;
import com.orderflow.util.ValidationUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class OrderService {
    private final CartStorage cartStorage;
    private final OrderStorage orderStorage;

    public OrderService(CartStorage cartStorage, OrderStorage orderStorage) {
        this.cartStorage = cartStorage;
        this.orderStorage = orderStorage;
    }

    public Order createOrder(Long userId) {
        ValidationUtils.validateId(userId);

        Cart cart = cartStorage.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("Cart not found for user: " + userId));

        if (cart.isEmpty()) {
            throw new IllegalArgumentException("Cart is empty");
        }

        List<OrderItem> orderItems = cart.getItems().stream()
                .map(item -> new OrderItem(
                        item.getProduct().getId(),
                        item.getProduct().getName(),
                        item.getCount(),
                        item.getProduct().getPrice()
                ))
                .collect(Collectors.toList());

        Order order = new Order(userId, orderItems, LocalDateTime.now());
        orderStorage.save(order);
        cart.clear();
        cartStorage.save(cart);

        return order;
    }
}