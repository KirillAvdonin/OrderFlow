package com.orderflow.service;

import com.orderflow.entity.User;
import com.orderflow.exception.UserNotFoundException;
import com.orderflow.storage.UserStorage;

import java.util.List;

public class UserService {

    private final UserStorage storage;

    public UserService(UserStorage storage) {
        this.storage = storage;
    }

    public User register(String email, String password, String role) {
        if (email == null || password == null || role == null) {
            throw new IllegalArgumentException("email, password и role не могут быть null");
        }
        if (storage.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Пользователь с таким email уже существует");
        }

        return new User(email, password, role);
    }

    public User getUserById(Long id) {
        validateId(id);
        return storage.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Пользователь с ID " + id + " не найден"));
    }

    public User getUserByEmail(String email) {
        if (email == null) {
            throw new IllegalArgumentException("Email не может быть null");
        }
        return storage.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("Пользователь с email " + email + " не найден"));
    }

    public List<User> getAllUsers() {
        return storage.findAll();
    }

    public boolean deleteUser(Long id) {
        validateId(id);
        if (storage.findById(id).isEmpty()) {
            throw new UserNotFoundException("Пользователь с ID " + id + " не найден");
        }
        return storage.deleteById(id);
    }

    private void validateId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("id должен быть положительным");
        }
    }
}