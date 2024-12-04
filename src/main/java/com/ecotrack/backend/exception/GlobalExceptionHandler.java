package com.ecotrack.backend.exception;

import com.ecotrack.backend.exception.admin.AdminAlreadyExistsException;
import com.ecotrack.backend.exception.mail.MailException;
import com.ecotrack.backend.exception.report.ReportNotFoundException;
import com.ecotrack.backend.exception.trashcan.TrashcanNotFoundException;
import com.ecotrack.backend.exception.type.TrashTypeAlreadyExistsException;
import com.ecotrack.backend.exception.type.TrashTypeNotFoundException;
import com.ecotrack.backend.exception.zone.ZoneNotFoundException;
import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.rto.ErrorRTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<BaseResponseRTO> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        String error = e.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
        return ResponseEntity
                .status(400)
                .body(new BaseResponseRTO(null, new ErrorRTO(error)));
    }

    @ExceptionHandler(TrashcanNotFoundException.class)
    public ResponseEntity<BaseResponseRTO> handleTrashcanNotFoundException(TrashcanNotFoundException e) {
        return ResponseEntity
                .status(404)
                .body(new BaseResponseRTO(null, new ErrorRTO(e.getMessage())));
    }

    @ExceptionHandler(TrashTypeNotFoundException.class)
    public ResponseEntity<BaseResponseRTO> handleTrashTypeNotFoundException(TrashTypeNotFoundException e) {
        return ResponseEntity
                .status(404)
                .body(new BaseResponseRTO(null, new ErrorRTO(e.getMessage())));
    }

    @ExceptionHandler(TrashTypeAlreadyExistsException.class)
    public ResponseEntity<BaseResponseRTO> handleTrashTypeAlreadyExistsException(TrashTypeAlreadyExistsException e) {
        return ResponseEntity
                .status(400)
                .body(new BaseResponseRTO(null, new ErrorRTO(e.getMessage())));
    }

    @ExceptionHandler(ReportNotFoundException.class)
    public ResponseEntity<BaseResponseRTO> handleReportNotFoundException(ReportNotFoundException e) {
        return ResponseEntity
                .status(404)
                .body(new BaseResponseRTO(null, new ErrorRTO(e.getMessage())));
    }

    @ExceptionHandler(ZoneNotFoundException.class)
    public ResponseEntity<BaseResponseRTO> handleZoneNotFoundException(ZoneNotFoundException e) {
        return ResponseEntity
                .status(404)
                .body(new BaseResponseRTO(null, new ErrorRTO(e.getMessage())));
    }

    @ExceptionHandler(AdminAlreadyExistsException.class)
    public ResponseEntity<BaseResponseRTO> handleAdminAlreadyExistsException(AdminAlreadyExistsException e) {
        return ResponseEntity
                .status(400)
                .body(new BaseResponseRTO(null, new ErrorRTO(e.getMessage())));
    }

    @ExceptionHandler(MailException.class)
    public ResponseEntity<BaseResponseRTO> handleMailException(MailException e) {
        return ResponseEntity
                .status(200)
                .body(new BaseResponseRTO(null, new ErrorRTO(e.getMessage())));
    }



}
