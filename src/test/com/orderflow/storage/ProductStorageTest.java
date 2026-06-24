package com.orderflow.storage;

import com.orderflow.entity.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ProductStorageTest {
    private ProductStorage storage;

    @BeforeEach
    void setUp() {
        storage = new ProductStorage();
    }

    @Test
    void save_ShouldGenerateIdAndSave() {
        Product product = new Product("Laptop", 50000, 10);
        Product saved = storage.save(product);
        assertNotNull(saved.getId());
        assertEquals(1L, saved.getId());
    }

    @Test
    void save_WithExistingId_ShouldKeepId() {
        Product product = new Product("Laptop", 50000, 10);
        product.setId(100L);
        Product saved = storage.save(product);
        assertEquals(100L, saved.getId());
    }

    @Test
    void findById_ShouldReturnProduct() {
        Product saved = storage.save(new Product("Phone", 30000, 5));
        Optional<Product> found = storage.findById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals("Phone", found.get().getName());
    }

    @Test
    void findById_NotFound_ShouldReturnEmpty() {
        Optional<Product> found = storage.findById(999L);
        assertTrue(found.isEmpty());
    }

    @Test
    void findAll_ShouldReturnAllProducts() {
        storage.save(new Product("Product1", 100, 1));
        storage.save(new Product("Product2", 200, 2));
        List<Product> all = storage.findAll();
        assertEquals(2, all.size());
    }

    @Test
    void deleteById_ShouldDeleteProduct() {
        Product saved = storage.save(new Product("Tablet", 20000, 3));
        assertTrue(storage.deleteById(saved.getId()));
        Optional<Product> found = storage.findById(saved.getId());
        assertTrue(found.isEmpty());
    }

    @Test
    void deleteById_NotFound_ShouldReturnFalse() {
        assertFalse(storage.deleteById(999L));
    }
}