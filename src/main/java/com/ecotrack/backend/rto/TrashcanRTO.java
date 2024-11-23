package com.ecotrack.backend.rto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TrashcanRTO {

    private Long id;
    private double latitude;
    private double longitude;
    private int fillingLevel;
    private int batteryLevel;
    private String trashType;

}
