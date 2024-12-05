package com.ecotrack.backend.exception.trashcan;

import com.ecotrack.backend.exception.trashtype.TrashTypeAlreadyExistsException;
import com.ecotrack.backend.exception.trashtype.TrashTypeNotFoundException;
import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.rto.ErrorRTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class TrashcanExceptionHandler {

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

}
