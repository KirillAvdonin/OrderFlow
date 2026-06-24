package com.orderflow.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CartTest {
    private Cart cart;
    private Product product;

    @BeforeEach
    void setUp() {
        cart = new Cart();
        cart.setUserId(1L);
        product = new Product("Laptop", 50000, 10);
        product.setId(1L);
    }

    @Test
    void addItem_ShouldAddNewItem() {
        CartItem item = new CartItem(product, 2);
        cart.addItem(item);
        assertEquals(1, cart.getItems().size());
        assertEquals(2, cart.getItems().get(0).getCount());
    }

    @Test
    void addItem_ExistingProduct_ShouldIncreaseCount() {
        CartItem item1 = new CartItem(product, 2);
        CartItem item2 = new CartItem(product, 3);
        cart.addItem(item1);
        cart.addItem(item2);
        assertEquals(1, cart.getItems().size());
        assertEquals(5, cart.getItems().get(0).getCount());
    }

    @Test
    void addItem_NullItem_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> cart.addItem(null));
    }

    @Test
    void removeItem_ShouldRemoveItem() {
        CartItem item = new CartItem(product, 2);
        cart.addItem(item);
        assertTrue(cart.removeItem(1L));
        assertTrue(cart.isEmpty());
    }

    @Test
    void removeItem_InvalidId_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> cart.removeItem(null));
        assertThrows(IllegalArgumentException.class,
                () -> cart.removeItem(0L));
        assertThrows(IllegalArgumentException.class,
                () -> cart.removeItem(-5L));
    }

    @Test
    void clear_ShouldClearCart() {
        cart.addItem(new CartItem(product, 2));
        assertTrue(cart.clear());
        assertTrue(cart.isEmpty());
    }

    @Test
    void clear_EmptyCart_ShouldReturnFalse() {
        assertFalse(cart.clear());
    }

    @Test
    void isEmpty_ShouldReturnTrueWhenEmpty() {
        assertTrue(cart.isEmpty());
    }

    @Test
    void getItems_ShouldReturnCopy() {
        cart.addItem(new CartItem(product, 2));
        var items = cart.getItems();
        assertEquals(1, items.size());
    }
}