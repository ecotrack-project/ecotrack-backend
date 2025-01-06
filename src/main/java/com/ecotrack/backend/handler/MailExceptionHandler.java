package com.ecotrack.backend.handler;

import com.ecotrack.backend.exception.mail.MailException;
import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.rto.ErrorRTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class MailExceptionHandler {

    /**
     * Handle MailException
     * @param e
     * @return ResponseEntity<BaseResponseRTO>
     */
    @ExceptionHandler(MailException.class)
    public ResponseEntity<BaseResponseRTO> handleMailException(MailException e) {
        return ResponseEntity
                .status(202)
                .body(new BaseResponseRTO(null, new ErrorRTO(e.getMessage())));
    }

}
