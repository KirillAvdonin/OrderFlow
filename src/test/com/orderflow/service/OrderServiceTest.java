package com.orderflow.service;

import com.orderflow.entity.Cart;
import com.orderflow.entity.Order;
import com.orderflow.entity.OrderItem;
import com.orderflow.entity.Product;
import com.orderflow.storage.CartStorage;
import com.orderflow.storage.OrderStorage;
import com.orderflow.storage.ProductStorage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {
    private OrderService service;
    private CartStorage cartStorage;
    private OrderStorage orderStorage;
    private ProductStorage productStorage;
    private Product testProduct;

    @BeforeEach
    void setUp() {
        cartStorage = new CartStorage();
        orderStorage = new OrderStorage();
        productStorage = new ProductStorage();
        service = new OrderService(cartStorage, orderStorage);

        testProduct = productStorage.save(new Product("Laptop", 50000, 10));
    }

    @Test
    void createOrder_ShouldCreateOrderAndClearCart() {
        CartService cartService = new CartService(cartStorage, productStorage);
        cartService.addToCart(1L, testProduct.getId(), 2);

        Order order = service.createOrder(1L);
        assertNotNull(order.getOrderId());
        assertEquals(1L, order.getUserId());
        assertEquals(1, order.getItems().size());

        OrderItem item = order.getItems().get(0);
        assertEquals(testProduct.getId(), item.getProductID());
        assertEquals("Laptop", item.getProductName());
        assertEquals(2, item.getQuantity());
        assertEquals(50000, item.getPriceAtOrder());

        Cart cart = cartStorage.findByUserId(1L).orElseThrow();
        assertTrue(cart.isEmpty());
    }

    @Test
    void createOrder_CartNotFound_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.createOrder(999L));
    }

    @Test
    void createOrder_CartIsEmpty_ShouldThrowException() {
        Cart emptyCart = new Cart();
        emptyCart.setUserId(1L);
        cartStorage.save(emptyCart);

        assertThrows(IllegalArgumentException.class,
                () -> service.createOrder(1L));
    }

    @Test
    void createOrder_UserIdIsNull_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.createOrder(null));
    }

    @Test
    void createOrder_UserIdIsZero_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.createOrder(0L));
    }

    @Test
    void createOrder_WithMultipleItems_ShouldPreserveItems() {
        Product product2 = productStorage.save(new Product("Phone", 30000, 5));

        CartService cartService = new CartService(cartStorage, productStorage);
        cartService.addToCart(1L, testProduct.getId(), 1);
        cartService.addToCart(1L, product2.getId(), 3);

        Order order = service.createOrder(1L);
        assertEquals(2, order.getItems().size());
    }
}