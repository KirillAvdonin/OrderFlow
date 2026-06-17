package com.orderflow.entity;

public class OrderItem {
    private final Long productID;
    private final String productName;
    private final int quantity;
    private final double priceAtOrder;

    public OrderItem(Long productID, String productName, int quantity, double priceAtOrder) {
        this.productID = productID;
        this.productName = productName;
        this.quantity = quantity;
        this.priceAtOrder = priceAtOrder;
    }

    public Long getProductID() {
        return productID;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPriceAtOrder() {
        return priceAtOrder;
    }

    @Override
    public String toString() {
        return "OrderItem{" +
                "productID=" + productID +
                ", productName='" + productName + '\'' +
                ", quantity=" + quantity +
                ", priceAtOrder=" + priceAtOrder +
                '}';
    }
}
