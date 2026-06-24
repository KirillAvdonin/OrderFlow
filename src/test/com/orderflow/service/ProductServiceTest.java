package com.orderflow.service;

import com.orderflow.entity.Product;
import com.orderflow.exception.ProductNotFoundException;
import com.orderflow.storage.ProductStorage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {
    private ProductService service;
    private ProductStorage storage;

    @BeforeEach
    void setUp() {
        storage = new ProductStorage();
        service = new ProductService(storage);
    }

    @Test
    void createProduct_ShouldCreateProduct() {
        Product product = service.createProduct("Laptop", 50000, 10);
        assertNotNull(product.getId());
        assertEquals("Laptop", product.getName());
        assertEquals(50000, product.getPrice());
        assertEquals(10, product.getStock());
    }

    @Test
    void createProduct_NameIsNull_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.createProduct(null, 50000, 10));
    }

    @Test
    void createProduct_NameIsEmpty_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.createProduct("", 50000, 10));
    }

    @Test
    void createProduct_NameIsBlank_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.createProduct("   ", 50000, 10));
    }

    @Test
    void createProduct_PriceIsZero_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.createProduct("Laptop", 0, 10));
    }

    @Test
    void createProduct_PriceIsNegative_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.createProduct("Laptop", -100, 10));
    }

    @Test
    void createProduct_StockIsNegative_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.createProduct("Laptop", 50000, -1));
    }

    @Test
    void getProductById_ShouldReturnProduct() {
        Product saved = service.createProduct("Phone", 30000, 5);
        Product found = service.getProductById(saved.getId());
        assertEquals(saved.getId(), found.getId());
        assertEquals("Phone", found.getName());
    }

    @Test
    void getProductById_NotFound_ShouldThrowException() {
        assertThrows(ProductNotFoundException.class,
                () -> service.getProductById(999L));
    }

    @Test
    void getProductById_IdIsNull_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.getProductById(null));
    }

    @Test
    void getProductById_IdIsZero_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.getProductById(0L));
    }

    @Test
    void getProductById_IdIsNegative_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.getProductById(-5L));
    }

    @Test
    void getAllProducts_ShouldReturnList() {
        service.createProduct("Product1", 100, 1);
        service.createProduct("Product2", 200, 2);
        assertEquals(2, service.getAllProducts().size());
    }

    @Test
    void getAllProducts_EmptyList_ShouldReturnEmptyList() {
        assertTrue(service.getAllProducts().isEmpty());
    }

    @Test
    void deleteProduct_ShouldDeleteProduct() {
        Product saved = service.createProduct("Tablet", 20000, 3);
        assertTrue(service.deleteProduct(saved.getId()));
        assertThrows(ProductNotFoundException.class,
                () -> service.getProductById(saved.getId()));
    }

    @Test
    void deleteProduct_NotFound_ShouldThrowException() {
        assertThrows(ProductNotFoundException.class,
                () -> service.deleteProduct(999L));
    }

    @Test
    void deleteProduct_IdIsNull_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.deleteProduct(null));
    }

    @Test
    void deleteProduct_IdIsZero_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.deleteProduct(0L));
    }
}