package com.ecotrack.backend.exception.mail;

import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.rto.ErrorRTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class MailExceptionHandler {

    @ExceptionHandler(MailException.class)
    public ResponseEntity<BaseResponseRTO> handleMailException(MailException e) {
        return ResponseEntity
                .status(202)
                .body(new BaseResponseRTO(null, new ErrorRTO(e.getMessage())));
    }

}
