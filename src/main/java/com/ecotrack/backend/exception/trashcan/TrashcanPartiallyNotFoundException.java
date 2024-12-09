package com.ecotrack.backend.exception.trashcan;

public class TrashcanPartiallyNotFoundException extends RuntimeException {

    public TrashcanPartiallyNotFoundException(String message) {
        super(message);
    }
}
