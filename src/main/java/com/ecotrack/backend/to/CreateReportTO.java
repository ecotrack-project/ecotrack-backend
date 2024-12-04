package com.ecotrack.backend.to;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CreateReportTO {

    @NotEmpty(message = "The email must not be empty.")
    private String email;

    @NotNull(message = "The trashcanId must not be null.")
    private Long trashcanId;

    @NotEmpty(message = "The description must not be empty.")
    @Size(max = 255, message = "The description must be between 1 and 255 characters.")
    private String description;

}
