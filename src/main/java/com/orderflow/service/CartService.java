package com.orderflow.service;

import com.orderflow.entity.Cart;
import com.orderflow.entity.CartItem;
import com.orderflow.entity.Product;
import com.orderflow.exception.ProductNotFoundException;
import com.orderflow.storage.CartStorage;
import com.orderflow.storage.ProductStorage;
import com.orderflow.util.ValidationUtils;

public class CartService {
    private final CartStorage cartStorage;
    private final ProductStorage productStorage;

    public CartService(CartStorage cartStorage, ProductStorage productStorage) {
        this.cartStorage = cartStorage;
        this.productStorage = productStorage;
    }

    public void addToCart(Long userId, Long productId, int count) {
        ValidationUtils.validateId(userId);
        ValidationUtils.validateId(productId);
        if (count <= 0) {
            throw new IllegalArgumentException("Count must be positive");
        }

        Product product = productStorage.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with ID: " + productId));

        Cart cart = cartStorage.findByUserId(userId)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUserId(userId);
                    return newCart;
                });

        CartItem item = new CartItem(product, count);
        cart.addItem(item);
        cartStorage.save(cart);
    }

    public Cart getCart(Long userId) {
        ValidationUtils.validateId(userId);
        return cartStorage.findByUserId(userId)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUserId(userId);
                    return newCart;
                });
    }

    public boolean removeFromCart(Long userId, Long productId) {
        ValidationUtils.validateId(userId);
        ValidationUtils.validateId(productId);
        Cart cart = cartStorage.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("Cart not found for user: " + userId));
        return cart.removeItem(productId);
    }

    public boolean clearCart(Long userId) {
        ValidationUtils.validateId(userId);
        Cart cart = cartStorage.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("Cart not found for user: " + userId));
        return cart.clear();
    }
}