package com.ecotrack.backend.handler;

import com.ecotrack.backend.exception.zone.ZoneNotFoundException;
import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.rto.ErrorRTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ZoneExceptionHandler {

    /**
     * Handle ZoneNotFoundException
     * @param e
     * @return ResponseEntity<BaseResponseRTO>
     */
    @ExceptionHandler(ZoneNotFoundException.class)
    public ResponseEntity<BaseResponseRTO> handleZoneNotFoundException(ZoneNotFoundException e) {
        return ResponseEntity
                .status(400)
                .body(new BaseResponseRTO(null, new ErrorRTO(e.getMessage())));
    }

}
