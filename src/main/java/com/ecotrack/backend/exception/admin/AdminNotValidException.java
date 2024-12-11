package com.ecotrack.backend.exception.admin;

public class AdminNotValidException extends RuntimeException {
    public AdminNotValidException(String message) {
        super(message);
    }
}
