package com.orderflow.service;

import com.orderflow.entity.Product;
import com.orderflow.exception.ProductNotFoundException;
import com.orderflow.storage.ProductStorage;

import java.util.List;
import java.util.Optional;

public class ProductService {
    private final ProductStorage storage;

    public ProductService(ProductStorage storage) {
        this.storage = storage;
    }

    public Product createProduct(String name, double price, int stock) {
        if (name == null || price <= 0 || stock < 0) {
            throw new IllegalArgumentException("Проверьте корректность введенных данных");
        }
        return storage.save(new Product(name, price, stock));
    }

    public Product getProductById(Long id) {
        validateId(id);

        Optional<Product> searchingProduct = storage.findByID(id);

        if (searchingProduct.isPresent()) {
            return searchingProduct.get();
        }

        throw new ProductNotFoundException("Продукт не найден. Проверьте корректность ввода данных");
    }

    public List<Product> getAllProducts() {
        return storage.findAll();
    }

    public boolean deleteProduct(Long id) {
        validateId(id);

        if (storage.findByID(id).isPresent()) {
            return storage.deleteByID(id);
        }
        throw new ProductNotFoundException("Продукт с указанным ID не найден");
    }

    private void validateId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("id должен быть положительным");
        }
    }
}



