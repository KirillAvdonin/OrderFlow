package com.orderflow.service;

import com.orderflow.entity.Cart;
import com.orderflow.entity.CartItem;
import com.orderflow.entity.Product;
import com.orderflow.exception.ProductNotFoundException;
import com.orderflow.storage.CartStorage;
import com.orderflow.storage.ProductStorage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CartServiceTest {
    private CartService service;
    private CartStorage cartStorage;
    private ProductStorage productStorage;
    private Product testProduct;

    @BeforeEach
    void setUp() {
        cartStorage = new CartStorage();
        productStorage = new ProductStorage();
        service = new CartService(cartStorage, productStorage);

        testProduct = productStorage.save(new Product("Laptop", 50000, 10));
    }

    @Test
    void addToCart_ShouldAddItemToCart() {
        service.addToCart(1L, testProduct.getId(), 2);
        Cart cart = service.getCart(1L);
        assertEquals(1, cart.getItems().size());
        assertEquals(2, cart.getItems().get(0).getCount());
    }

    @Test
    void addToCart_UserDoesNotHaveCart_ShouldCreateNewCart() {
        service.addToCart(99L, testProduct.getId(), 1);
        Cart cart = service.getCart(99L);
        assertNotNull(cart);
        assertEquals(1, cart.getItems().size());
    }

    @Test
    void addToCart_ProductNotFound_ShouldThrowException() {
        assertThrows(ProductNotFoundException.class,
                () -> service.addToCart(1L, 999L, 1));
    }

    @Test
    void addToCart_UserIdIsNull_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addToCart(null, testProduct.getId(), 1));
    }

    @Test
    void addToCart_ProductIdIsNull_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addToCart(1L, null, 1));
    }

    @Test
    void addToCart_CountIsZero_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addToCart(1L, testProduct.getId(), 0));
    }

    @Test
    void addToCart_CountIsNegative_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addToCart(1L, testProduct.getId(), -5));
    }

    @Test
    void getCart_ShouldReturnCart() {
        service.addToCart(1L, testProduct.getId(), 1);
        Cart cart = service.getCart(1L);
        assertEquals(1, cart.getItems().size());
    }

    @Test
    void getCart_UserDoesNotHaveCart_ShouldReturnEmptyCart() {
        Cart cart = service.getCart(999L);
        assertNotNull(cart);
        assertTrue(cart.isEmpty());
    }

    @Test
    void getCart_UserIdIsNull_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.getCart(null));
    }

    @Test
    void removeFromCart_ShouldRemoveItem() {
        service.addToCart(1L, testProduct.getId(), 1);
        assertTrue(service.removeFromCart(1L, testProduct.getId()));
        Cart cart = service.getCart(1L);
        assertTrue(cart.isEmpty());
    }

    @Test
    void removeFromCart_ProductNotFoundInCart_ShouldReturnFalse() {
        service.addToCart(1L, testProduct.getId(), 1);
        assertFalse(service.removeFromCart(1L, 999L));
    }

    @Test
    void removeFromCart_CartNotFound_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.removeFromCart(999L, testProduct.getId()));
    }

    @Test
    void clearCart_ShouldClearCart() {
        service.addToCart(1L, testProduct.getId(), 1);
        assertTrue(service.clearCart(1L));
        Cart cart = service.getCart(1L);
        assertTrue(cart.isEmpty());
    }

    @Test
    void clearCart_CartNotFound_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.clearCart(999L));
    }

    @Test
    void clearCart_CartAlreadyEmpty_ShouldReturnFalse() {
        service.addToCart(1L, testProduct.getId(), 1);
        service.clearCart(1L);
        assertFalse(service.clearCart(1L));
    }
}