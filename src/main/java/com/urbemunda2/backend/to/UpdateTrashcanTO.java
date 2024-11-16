package com.urbemunda2.backend.to;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class UpdateTrashcanTO {

    private int fillingLevel;
    private int batteryLevel;

}
