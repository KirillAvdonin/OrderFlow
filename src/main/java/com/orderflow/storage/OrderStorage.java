package com.orderflow.storage;

import com.orderflow.entity.Order;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderStorage {
    private final Map<Long, List<Order>> ordersByUser = new HashMap<>();
    private Long nextOrderId = 1L;

    public Order save(Order order) {
        if (order.getOrderId() == null) {
            order.setOrderId(nextOrderId);
            nextOrderId++;
        }

        List<Order> ordersList = ordersByUser.get(order.getUserId());

        if (ordersList == null) {
            ordersList = new ArrayList<>();
            ordersByUser.put(order.getUserId(), ordersList);
        }

        ordersList.add(order);


        return order;
    }

    public List<Order> findByUserId(Long userId) {

        if(ordersByUser.get(userId) == null){
           return List.of();
       }

        return List.copyOf(ordersByUser.get(userId));
    }
}
