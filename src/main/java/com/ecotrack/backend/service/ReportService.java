package com.ecotrack.backend.service;

import com.ecotrack.backend.repository.ReportRepository;
import com.ecotrack.backend.repository.TrashcanRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.ecotrack.backend.entity.Report;
import com.ecotrack.backend.exception.report.ReportNotFoundException;
import com.ecotrack.backend.producer.MessageProducer;
import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.rto.ErrorRTO;
import com.ecotrack.backend.rto.ReportRTO;
import com.ecotrack.backend.to.CreateReportTO;
import com.ecotrack.backend.to.MailTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportService {

    @Autowired
    private ReportRepository reportRepository;

    @Autowired
    private TrashcanRepository trashcanRepository;

    @Autowired
    private MessageProducer messageProducer;

    public BaseResponseRTO createReport(CreateReportTO createReportTO) {

        Report report = new Report();
        report.setUserEmail(createReportTO.getEmail());
        report.setDescription(createReportTO.getDescription());
        report.setTrashcan(trashcanRepository.findTrashcanById(createReportTO.getTrashcanId()));

        reportRepository.save(report);

        MailTO mailTO = new MailTO(
                createReportTO.getEmail(),
                "Report received!",
                "Your report for the selected trashcan has been received. Thank you for your contribution!\n" +
                        "The text of your report is: " + createReportTO.getDescription()
        );

        try {
            messageProducer.sendMessage(mailTO);
        } catch (JsonProcessingException e) {
            return new BaseResponseRTO(null, new ErrorRTO("Error sending email"));
        }

        return new BaseResponseRTO("Report created", null);

    }

    public BaseResponseRTO getReportList() throws ReportNotFoundException {

        List<ReportRTO> reportsToReturn = this.reportRepository.findReportList();

        if (reportsToReturn == null)
            throw new ReportNotFoundException("Report not found.");

        return new BaseResponseRTO(reportsToReturn, null);

    }


}
