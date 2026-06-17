package com.orderflow.service;

import com.orderflow.entity.Cart;
import com.orderflow.entity.CartItem;
import com.orderflow.entity.Product;
import com.orderflow.exception.ProductNotFoundException;
import com.orderflow.storage.CartStorage;
import com.orderflow.storage.ProductStorage;

import java.util.Optional;

public class CartService {
    private final CartStorage cartStorage;
    private final ProductStorage productStorage;

    public CartService(CartStorage cartStorage, ProductStorage productStorage) {
        this.cartStorage = cartStorage;
        this.productStorage = productStorage;
    }

    public void addToCart(Long userId, Long productId, int count) {

        Optional<Product> productOpt = productStorage.findByID(productId);
        if (productOpt.isEmpty()) {
            throw new ProductNotFoundException("Продукт не найден");
        }
        Product product = productOpt.get();


        Optional<Cart> cartOpt = cartStorage.findByUserId(userId);

        Cart cart;
        if (cartOpt.isEmpty()) {

            cart = new Cart();
            cart.setUserId(userId);
        } else {

            cart = cartOpt.get();
        }


        CartItem item = new CartItem(product, count);
        cart.addItem(item);

        cartStorage.save(cart);
    }

    public Optional<Cart> getCart(Long userId) {
        return cartStorage.findByUserId(userId);
    }

    public boolean removeFromCart(Long userId, Long productId){
        if (cartStorage.findByUserId(userId).isPresent()){
            return cartStorage.findByUserId(userId).get().removeItem(productId);
        }
        throw new IllegalArgumentException("Продукт с указанным ID отсутствует в корзине");
    }

    public boolean clearCart(Long userId){
        if(cartStorage.findByUserId(userId).isPresent()){
           return cartStorage.findByUserId(userId).get().removeAllItems();
        }
        throw new IllegalArgumentException("У пользователя отсутствует корзина");
    }
}
