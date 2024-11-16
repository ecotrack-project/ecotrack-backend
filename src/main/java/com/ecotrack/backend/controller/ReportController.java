package com.ecotrack.backend.controller;

import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.rto.ErrorRTO;
import com.ecotrack.backend.service.ReportService;
import com.ecotrack.backend.to.CreateReportTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @PostMapping("/create")
    public ResponseEntity<BaseResponseRTO> createReport(@RequestBody CreateReportTO createReportTO) {

        BaseResponseRTO response = reportService.createReport(createReportTO);

        if (response.getErrorRTO() != null) {
            return ResponseEntity.badRequest().body(response);
        }

        return ResponseEntity.ok(response);

    }

    @GetMapping("/list")
    public ResponseEntity<BaseResponseRTO> getReportList() {

        try {
            BaseResponseRTO response = reportService.getReportList();

            return ResponseEntity.ok(response);
        } catch (Exception e) {

            return ResponseEntity.badRequest().body(new BaseResponseRTO(null, new ErrorRTO(e.getMessage())));
        }

    }

}
