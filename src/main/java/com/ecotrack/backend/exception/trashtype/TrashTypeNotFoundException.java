package com.ecotrack.backend.exception.trashtype;

public class TrashTypeNotFoundException extends RuntimeException {
    public TrashTypeNotFoundException(String message) {
        super(message);
    }
}
