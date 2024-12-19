package com.ecotrack.backend.to;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MailTO {

    @NotEmpty(message = "The email must not be empty.")
    @Email(message = "Insert a valid email address.")
    private String to;

    @NotEmpty(message = "The subject must not be empty.")
    @Size(max = 255, message = "The subject must be between 1 and 255 characters.")
    private String subject;

    @Size(max = 255, message = "The body must be between 1 and 255 characters.")
    private String body;

}
