package com.ecotrack.backend.controller;

import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.service.ReportService;
import com.ecotrack.backend.to.CreateReportTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    /**
     * Create a new report
     * @param createReportTO
     * @return
     */
    @PostMapping("/create")
    public ResponseEntity<BaseResponseRTO> createReport(@RequestBody @Valid CreateReportTO createReportTO) {

        BaseResponseRTO response = reportService.createReport(createReportTO);
        return ResponseEntity.ok(response);

    }

    /**
     * Get the list of reports
     * @return
     */
    @GetMapping("/list")
    public ResponseEntity<BaseResponseRTO> getReportList() {

        BaseResponseRTO response = reportService.getReportList();
        return ResponseEntity.ok(response);

    }

}
