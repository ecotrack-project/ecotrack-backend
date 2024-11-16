package com.ecotrack.backend.to;


import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class CreateTrashcanTO {

    private double latitude;
    private double longitude;
    private Long trashTypeId;

}
