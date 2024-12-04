package com.ecotrack.backend.exception.mail;

public class MailException extends RuntimeException {
    public MailException(String message) {
        super(message);
    }
}
