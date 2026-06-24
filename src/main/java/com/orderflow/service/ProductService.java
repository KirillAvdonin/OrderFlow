package com.orderflow.service;

import com.orderflow.entity.Product;
import com.orderflow.exception.ProductNotFoundException;
import com.orderflow.storage.ProductStorage;
import com.orderflow.util.ValidationUtils;

import java.util.List;

public class ProductService {
    private final ProductStorage storage;

    public ProductService(ProductStorage storage) {
        this.storage = storage;
    }

    public Product createProduct(String name, double price, int stock) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty");
        }
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }
        return storage.save(new Product(name, price, stock));
    }

    public Product getProductById(Long id) {
        ValidationUtils.validateId(id);
        return storage.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with ID: " + id));
    }

    public List<Product> getAllProducts() {
        return storage.findAll();
    }

    public boolean deleteProduct(Long id) {
        ValidationUtils.validateId(id);
        if (storage.findById(id).isEmpty()) {
            throw new ProductNotFoundException("Product not found with ID: " + id);
        }
        return storage.deleteById(id);
    }
}