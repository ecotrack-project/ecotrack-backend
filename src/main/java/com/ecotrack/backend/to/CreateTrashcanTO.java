package com.ecotrack.backend.to;


import com.ecotrack.backend.validation.CoordinateDoubleConstraint;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class CreateTrashcanTO {

    @CoordinateDoubleConstraint(message = "Insert a valid latitude.")
    private Double latitude;

    @CoordinateDoubleConstraint(message = "Insert a valid longitude.")
    private Double longitude;

    @NotNull(message = "The trash type id must not be null.")
    private Long trashTypeId;

}
