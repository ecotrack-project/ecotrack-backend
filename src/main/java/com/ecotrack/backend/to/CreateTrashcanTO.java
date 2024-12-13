package com.ecotrack.backend.to;


import com.ecotrack.backend.validation.CoordinateDoubleConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class CreateTrashcanTO {

    @CoordinateDoubleConstraint(message = "Insert a valid latitude.")
    private Double latitude;

    @CoordinateDoubleConstraint(message = "Insert a valid longitude.")
    private Double longitude;

    private Long trashTypeId;

}
