package com.ecotrack.backend.rto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BaseResponseRTO {

    private Object response;
    private ErrorRTO errorRTO;

}
