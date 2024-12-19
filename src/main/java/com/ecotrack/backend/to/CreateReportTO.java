package com.ecotrack.backend.to;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CreateReportTO {

    @NotEmpty(message = "The email must not be empty.")
    @Email(message = "Insert a valid email address.")
    private String email;

    @NotNull(message = "The trashcan id must not be null.")
    @Min(value = 1, message = "The trashcan id must be greater than 0.")
    private Long trashcanId;

    @NotEmpty(message = "The description must not be empty.")
    @Size(max = 255, message = "The description must be between 1 and 255 characters.")
    private String description;

}
