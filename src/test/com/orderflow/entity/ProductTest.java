package com.orderflow.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {
    @Test
    void constructor_ShouldSetFields() {
        Product product = new Product("Laptop", 50000, 10);
        assertEquals("Laptop", product.getName());
        assertEquals(50000, product.getPrice());
        assertEquals(10, product.getStock());
    }

    @Test
    void equals_ShouldCompareById() {
        Product p1 = new Product("Laptop", 50000, 10);
        p1.setId(1L);
        Product p2 = new Product("Phone", 30000, 5);
        p2.setId(1L);
        assertEquals(p1, p2);
    }

    @Test
    void hashCode_ShouldBeSameForSameId() {
        Product p1 = new Product("Laptop", 50000, 10);
        p1.setId(1L);
        Product p2 = new Product("Phone", 30000, 5);
        p2.setId(1L);
        assertEquals(p1.hashCode(), p2.hashCode());
    }
}