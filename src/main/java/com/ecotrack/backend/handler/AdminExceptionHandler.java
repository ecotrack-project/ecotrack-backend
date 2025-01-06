package com.ecotrack.backend.handler;

import com.ecotrack.backend.exception.admin.AdminAlreadyExistsException;
import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.rto.ErrorRTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class AdminExceptionHandler {

    /**
     * Handle AdminAlreadyExistsException
     * @param e
     * @return ResponseEntity<BaseResponseRTO>
     */
    @ExceptionHandler(AdminAlreadyExistsException.class)
    public ResponseEntity<BaseResponseRTO> handleAdminAlreadyExistsException(AdminAlreadyExistsException e) {
        return ResponseEntity
                .status(400)
                .body(new BaseResponseRTO(null, new ErrorRTO(e.getMessage())));
    }

}
