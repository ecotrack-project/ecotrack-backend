package com.ecotrack.backend.exception.trashcan;

public class TrashcanNotFoundException extends RuntimeException {
    public TrashcanNotFoundException(String message) {
        super(message);
    }
}
