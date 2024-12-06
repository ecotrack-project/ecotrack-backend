package com.ecotrack.backend.to;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class CreateTrashTypeTO {

    @NotEmpty(message = "The trash type description must not be empty.")
    @Size(max = 255, message = "The trash type description must be between 1 and 100 characters.")
    private String trashTypeDescription;

}
