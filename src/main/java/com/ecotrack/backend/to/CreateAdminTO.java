package com.ecotrack.backend.to;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateAdminTO {

    @NotEmpty(message = "Name is required.")
    @Size(max = 50, message = "Name must be less than 50 characters.")
    private String name;

    @NotEmpty(message = "Surname is required.")
    @Size(max = 50, message = "Surname must be less than 50 characters.")
    private String surname;

    @NotEmpty(message = "Email is required.")
    @Email(message = "Insert a valid email address.")
    private String email;

    @NotEmpty(message = "Password is required.")
    @Size(min = 8, max = 50, message = "Password must be between 8 and 50 characters.")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",
            message = "La password deve contenere almeno una lettera maiuscola, una lettera minuscola, un numero e un carattere speciale."
    )
    private String password;

}
