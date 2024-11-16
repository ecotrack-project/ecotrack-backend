package com.urbemunda2.backend.exception.admin;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

public class AdminAlreadyExistsException extends RuntimeException{

    public AdminAlreadyExistsException(String message) {
        super(message);
    }
}



