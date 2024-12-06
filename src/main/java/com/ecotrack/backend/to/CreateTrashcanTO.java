package com.ecotrack.backend.to;


import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.format.annotation.NumberFormat;

@AllArgsConstructor
@Getter
public class CreateTrashcanTO {

    @NotEmpty(message = "The latitude must not be empty.")
    @Pattern(
            regexp = "^\\d+(\\.\\d{1,20})?$",
            message = "Latitude must have at most 20 decimal digits."
    )
    private double latitude;

    @NotEmpty(message = "The longitude must not be empty.")
    @Pattern(
            regexp = "^\\d+(\\.\\d{1,20})?$",
            message = "Longitude must have at most 20 decimal digits."
    )
    private double longitude;

    @NotEmpty(message = "The trash type id must not be empty.")
    private Long trashTypeId;

}
