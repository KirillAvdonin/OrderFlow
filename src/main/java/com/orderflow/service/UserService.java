package com.orderflow.service;

import com.orderflow.entity.User;
import com.orderflow.exception.UserNotFoundException;
import com.orderflow.storage.UserStorage;
import com.orderflow.util.ValidationUtils;

import java.util.List;

public class UserService {
    private final UserStorage storage;

    public UserService(UserStorage storage) {
        this.storage = storage;
    }

    public User register(String email, String password, String role) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
        if (password == null || password.length() < 6) {
            throw new IllegalArgumentException("Password must be at least 6 characters");
        }
        if (role == null || role.isBlank()) {
            throw new IllegalArgumentException("Role cannot be empty");
        }
        if (storage.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("User with this email already exists");
        }
        return storage.save(new User(email, password, role));
    }

    public User getUserById(Long id) {
        ValidationUtils.validateId(id);
        return storage.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + id));
    }

    public User getUserByEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
        return storage.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found with email: " + email));
    }

    public List<User> getAllUsers() {
        return storage.findAll();
    }

    public boolean deleteUser(Long id) {
        ValidationUtils.validateId(id);
        if (storage.findById(id).isEmpty()) {
            throw new UserNotFoundException("User not found with ID: " + id);
        }
        return storage.deleteById(id);
    }
}