package com.ecotrack.backend.to;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class UpdateTrashcanTO {

    @NotNull
    @Min(value = 0, message = "The filling level must be between 0 and 100")
    @Max(value = 100, message = "The filling level must be between 0 and 100")
    private int fillingLevel;

    @NotNull
    @Min(value = 0, message = "The battery level must be between 0 and 100")
    @Max(value = 100, message = "The battery level must be between 0 and 100")
    private int batteryLevel;

}
