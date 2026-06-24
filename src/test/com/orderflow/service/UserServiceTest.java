package com.orderflow.service;

import com.orderflow.entity.User;
import com.orderflow.exception.UserNotFoundException;
import com.orderflow.storage.UserStorage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {
    private UserService service;
    private UserStorage storage;

    @BeforeEach
    void setUp() {
        storage = new UserStorage();
        service = new UserService(storage);
    }

    @Test
    void register_ShouldCreateUser() {
        User user = service.register("test@mail.com", "password123", "USER");
        assertNotNull(user.getId());
        assertEquals("test@mail.com", user.getEmail());
        assertEquals("password123", user.getPassword());
        assertEquals("USER", user.getRole());
    }

    @Test
    void register_EmailIsNull_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.register(null, "pass", "USER"));
    }

    @Test
    void register_EmailIsEmpty_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.register("", "pass", "USER"));
    }

    @Test
    void register_EmailIsBlank_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.register("   ", "pass", "USER"));
    }

    @Test
    void register_PasswordTooShort_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.register("test@mail.com", "12345", "USER"));
    }

    @Test
    void register_PasswordIsNull_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.register("test@mail.com", null, "USER"));
    }

    @Test
    void register_RoleIsNull_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.register("test@mail.com", "password123", null));
    }

    @Test
    void register_RoleIsEmpty_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.register("test@mail.com", "password123", ""));
    }

    @Test
    void register_DuplicateEmail_ShouldThrowException() {
        service.register("duplicate@mail.com", "pass123", "USER");
        assertThrows(IllegalArgumentException.class,
                () -> service.register("duplicate@mail.com", "pass456", "ADMIN"));
    }

    @Test
    void getUserById_ShouldReturnUser() {
        User saved = service.register("test@mail.com", "pass123", "USER");
        User found = service.getUserById(saved.getId());
        assertEquals(saved.getId(), found.getId());
        assertEquals("test@mail.com", found.getEmail());
    }

    @Test
    void getUserById_NotFound_ShouldThrowException() {
        assertThrows(UserNotFoundException.class,
                () -> service.getUserById(999L));
    }

    @Test
    void getUserById_IdIsNull_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.getUserById(null));
    }

    @Test
    void getUserByEmail_ShouldReturnUser() {
        service.register("email@mail.com", "pass123", "USER");
        User found = service.getUserByEmail("email@mail.com");
        assertEquals("email@mail.com", found.getEmail());
    }

    @Test
    void getUserByEmail_NotFound_ShouldThrowException() {
        assertThrows(UserNotFoundException.class,
                () -> service.getUserByEmail("notfound@mail.com"));
    }

    @Test
    void getUserByEmail_EmailIsNull_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.getUserByEmail(null));
    }

    @Test
    void getUserByEmail_EmailIsEmpty_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.getUserByEmail(""));
    }

    @Test
    void getAllUsers_ShouldReturnList() {
        service.register("user1@mail.com", "pass1", "USER");
        service.register("user2@mail.com", "pass2", "ADMIN");
        assertEquals(2, service.getAllUsers().size());
    }

    @Test
    void deleteUser_ShouldDeleteUser() {
        User saved = service.register("delete@mail.com", "pass123", "USER");
        assertTrue(service.deleteUser(saved.getId()));
        assertThrows(UserNotFoundException.class,
                () -> service.getUserById(saved.getId()));
    }

    @Test
    void deleteUser_NotFound_ShouldThrowException() {
        assertThrows(UserNotFoundException.class,
                () -> service.deleteUser(999L));
    }

    @Test
    void deleteUser_IdIsNull_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.deleteUser(null));
    }
}