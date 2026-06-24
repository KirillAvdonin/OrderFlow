package com.orderflow.util;

public class ValidationUtils {
    public static void validateId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID должен быть больше нуля и не равен null");
        }
    }
}