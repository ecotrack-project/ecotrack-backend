package com.ecotrack.backend.handler;

import com.ecotrack.backend.exception.trashcan.TrashcanNotFoundException;
import com.ecotrack.backend.exception.trashcan.TrashcanPartiallyNotFoundException;
import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.rto.ErrorRTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class TrashcanExceptionHandler {

    /**
     * Handle TrashcanNotFoundException
     * @param e
     * @return ResponseEntity<BaseResponseRTO>
     */
    @ExceptionHandler(TrashcanNotFoundException.class)
    public ResponseEntity<BaseResponseRTO> handleTrashcanNotFoundException(TrashcanNotFoundException e) {
        return ResponseEntity
                .status(404)
                .body(new BaseResponseRTO(null, new ErrorRTO(e.getMessage())));
    }

    /**
     * Handle TrashcanPartiallyNotFoundException
     * @param e
     * @return ResponseEntity<BaseResponseRTO>
     */
    @ExceptionHandler(TrashcanPartiallyNotFoundException.class)
    public ResponseEntity<BaseResponseRTO> handleTrashcanPartiallyNotFoundException(TrashcanPartiallyNotFoundException e) {
        return ResponseEntity
                .status(207)
                .body(new BaseResponseRTO(null, new ErrorRTO(e.getMessage())));
    }

}
