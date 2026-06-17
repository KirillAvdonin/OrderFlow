package com.orderflow.service;

import com.orderflow.entity.Cart;
import com.orderflow.entity.CartItem;
import com.orderflow.entity.Order;
import com.orderflow.entity.OrderItem;
import com.orderflow.storage.CartStorage;
import com.orderflow.storage.OrderStorage;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OrderService {
    private final CartStorage cartStorage;
    private final OrderStorage orderStorage;

    public OrderService(CartStorage cartStorage,OrderStorage orderStorage){
        this.cartStorage = cartStorage;
        this.orderStorage = orderStorage;
    }

    public Order createOrder(Long userId) {
        List<OrderItem> orderItems = new ArrayList<>();
        Optional<Cart> cartOpt = cartStorage.findByUserId(userId);

        if (cartOpt.isEmpty()) {
            throw new IllegalArgumentException("Корзина не найдена");
        }

        Cart userCart = cartOpt.get();

        if (userCart.getItems().isEmpty()) {
            throw new IllegalArgumentException("Ваша корзина пуста");
        }

        for (CartItem item : userCart.getItems()) {
            orderItems.add(new OrderItem(item.getProduct().getId(), item.getProduct().getName(), item.getCount(), item.getProduct().getPrice()));
        }

        Order order = new Order(userId, orderItems, LocalDateTime.now());

        orderStorage.save(order);

        userCart.removeAllItems();

        cartStorage.save(userCart);

        return order;

    }
}
