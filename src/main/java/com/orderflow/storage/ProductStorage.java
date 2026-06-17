package com.orderflow.storage;

import com.orderflow.entity.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductStorage {
    private final List<Product> products = new ArrayList<>();
    private long nextId = 1;

    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(nextId);
            nextId++;
        }

        products.add(product);

        return product;
    }

    public Optional<Product> findByID(Long id) {
        return products.stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    public List<Product> findAll() {
        return List.copyOf(products);
    }

    public boolean deleteByID(Long id) {
        return products.removeIf(p -> p.getId().equals(id));
    }
}error: cannot spawn git-credential-manager: Exec format error
error: cannot spawn git-credential-manager: Exec format error
remote: Invalid username or token. Password authentication is not supported for Git operations.
