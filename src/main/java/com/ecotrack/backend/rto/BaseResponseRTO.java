package com.ecotrack.backend.rto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BaseResponseRTO {

    private Object response;
    private ErrorRTO errorRTO;

}
