package com.ecotrack.backend.handler;

import com.ecotrack.backend.exception.report.ReportNotFoundException;
import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.rto.ErrorRTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ReportExceptionHandler {

    /**
     * Handle ReportNotFoundException
     * @param e
     * @return ResponseEntity<BaseResponseRTO>
     */
    @ExceptionHandler(ReportNotFoundException.class)
    public ResponseEntity<BaseResponseRTO> handleReportNotFoundException(ReportNotFoundException e) {
        return ResponseEntity
                .status(404)
                .body(new BaseResponseRTO(null, new ErrorRTO(e.getMessage())));
    }

}
