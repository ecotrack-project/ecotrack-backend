package com.ecotrack.backend.exception.trashtype;

public class TrashTypeAlreadyExistsException extends RuntimeException {
    public TrashTypeAlreadyExistsException(String message) {
        super(message);
    }
}
