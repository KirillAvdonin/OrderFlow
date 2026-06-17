package com.orderflow.entity;

import com.orderflow.enums.OrderStatus;

import java.time.LocalDateTime;
import java.util.List;

public class Order {
    private final Long userId;
    private final List<OrderItem> items;
    private final LocalDateTime createdDate;

    private Long orderId;
    private OrderStatus status;

    public Order(Long userId, List<OrderItem> items, LocalDateTime createdDate) {
        this.userId = userId;
        this.items = items;
        this.createdDate = createdDate;
        this.status = OrderStatus.NEW;
    }

    public Long getOrderId() {
        return orderId;
    }

    public Long getUserId() {
        return userId;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", userId=" + userId +
                ", items=" + items +
                ", createdDate=" + createdDate +
                ", status=" + status +
                '}';
    }
}
