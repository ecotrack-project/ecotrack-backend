package com.ecotrack.backend.to;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class UpdateTrashcanTO {

    @NotNull(message = "The trashcan id must not be null.")
    private Long trashcanId;

    @NotNull(message = "The filling level must not be null.")
    @Min(value = 0, message = "The filling level must be between 0 and 100.")
    @Max(value = 100, message = "The filling level must be between 0 and 100.")
    private int fillingLevel;

    @NotNull(message = "The battery level must not be null.")
    @Min(value = 0, message = "The battery level must be between 0 and 100.")
    @Max(value = 100, message = "The battery level must be between 0 and 100.")
    private int batteryLevel;

}
