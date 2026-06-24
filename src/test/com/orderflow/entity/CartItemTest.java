package com.orderflow.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CartItemTest {
    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product("Laptop", 50000, 10);
        product.setId(1L);
    }

    @Test
    void constructor_ShouldSetFields() {
        CartItem item = new CartItem(product, 2);
        assertEquals(product, item.getProduct());
        assertEquals(2, item.getCount());
    }

    @Test
    void equals_ShouldCompareByProductId() {
        CartItem item1 = new CartItem(product, 2);
        Product sameProduct = new Product("Laptop", 50000, 10);
        sameProduct.setId(1L);
        CartItem item2 = new CartItem(sameProduct, 3);
        assertEquals(item1, item2);
    }

    @Test
    void hashCode_ShouldBeSameForSameProductId() {
        CartItem item1 = new CartItem(product, 2);
        Product sameProduct = new Product("Laptop", 50000, 10);
        sameProduct.setId(1L);
        CartItem item2 = new CartItem(sameProduct, 3);
        assertEquals(item1.hashCode(), item2.hashCode());
    }
}