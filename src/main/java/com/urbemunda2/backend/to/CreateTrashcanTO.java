package com.urbemunda2.backend.to;


import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class CreateTrashcanTO {

    private double latitude;
    private double longitude;
    private Long trashTypeId;

}
