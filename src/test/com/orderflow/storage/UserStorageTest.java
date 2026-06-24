package com.orderflow.storage;

import com.orderflow.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class UserStorageTest {
    private UserStorage storage;

    @BeforeEach
    void setUp() {
        storage = new UserStorage();
    }

    @Test
    void save_ShouldGenerateId() {
        User user = new User("test@mail.com", "pass", "USER");
        User saved = storage.save(user);
        assertNotNull(saved.getId());
        assertEquals(1L, saved.getId());
    }

    @Test
    void findByEmail_ShouldReturnUser() {
        storage.save(new User("test@mail.com", "pass", "USER"));
        Optional<User> found = storage.findByEmail("test@mail.com");
        assertTrue(found.isPresent());
        assertEquals("test@mail.com", found.get().getEmail());
    }

    @Test
    void findByEmail_NotFound_ShouldReturnEmpty() {
        Optional<User> found = storage.findByEmail("notfound@mail.com");
        assertTrue(found.isEmpty());
    }

    @Test
    void findById_ShouldReturnUser() {
        User saved = storage.save(new User("test@mail.com", "pass", "USER"));
        Optional<User> found = storage.findById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals("test@mail.com", found.get().getEmail());
    }

    @Test
    void deleteById_ShouldDeleteUser() {
        User saved = storage.save(new User("test@mail.com", "pass", "USER"));
        assertTrue(storage.deleteById(saved.getId()));
        assertTrue(storage.findById(saved.getId()).isEmpty());
    }

    @Test
    void deleteById_NotFound_ShouldReturnFalse() {
        assertFalse(storage.deleteById(999L));
    }
}