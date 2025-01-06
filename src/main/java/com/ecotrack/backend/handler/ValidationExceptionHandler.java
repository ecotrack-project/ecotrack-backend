package com.ecotrack.backend.handler;

import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.rto.ErrorRTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ValidationExceptionHandler {

    /**
     * Handle MethodArgumentNotValidException
     * @param e
     * @return ResponseEntity<BaseResponseRTO>
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<BaseResponseRTO> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        String error = e.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
        return ResponseEntity
                .status(400)
                .body(new BaseResponseRTO(null, new ErrorRTO(error)));
    }

}
