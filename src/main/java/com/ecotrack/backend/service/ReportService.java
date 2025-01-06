package com.ecotrack.backend.service;

import com.ecotrack.backend.entity.Report;
import com.ecotrack.backend.entity.Trashcan;
import com.ecotrack.backend.exception.mail.MailException;
import com.ecotrack.backend.exception.report.ReportNotFoundException;
import com.ecotrack.backend.exception.trashcan.TrashcanNotFoundException;
import com.ecotrack.backend.producer.MessageProducer;
import com.ecotrack.backend.repository.ReportRepository;
import com.ecotrack.backend.repository.TrashcanRepository;
import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.rto.ReportRTO;
import com.ecotrack.backend.to.CreateReportTO;
import com.ecotrack.backend.to.MailTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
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

    /**
     * Create a new Report
     * @param createReportTO
     * @return BaseResponseRTO
     */
    public BaseResponseRTO createReport(CreateReportTO createReportTO) {

        Trashcan existingTrashcan = trashcanRepository.findTrashcanById(createReportTO.getTrashcanId());

        if (existingTrashcan == null)
            throw new TrashcanNotFoundException("Trashcan not found.");

        String description = this.sanitizeDescription(createReportTO.getDescription());

        Report report = new Report();
        report.setUserEmail(createReportTO.getEmail());
        report.setDescription(description);
        report.setTrashcan(existingTrashcan);

        reportRepository.save(report);

        MailTO mailTO = new MailTO(
                createReportTO.getEmail(),
                "Report received!",
                "Your report for the selected trashcan has been received. Thank you for your contribution!\n" +
                        "The text of your report is: " + description
        );

        try {
            messageProducer.sendMessage(mailTO);
        } catch (Exception e) {
            throw new MailException("Report received correctly, but there was an error sending email.");
        }

        return new BaseResponseRTO("Report created", null);

    }

    /**
     * Get the list of reports
     * @return BaseResponseRTO
     */
    public BaseResponseRTO getReportList() {

        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        List<ReportRTO> reportsToReturn = this.reportRepository.findReportListByAdminId(userDetails.getIdAdmin());

        if (reportsToReturn == null)
            throw new ReportNotFoundException("Reports not found.");

        return new BaseResponseRTO(reportsToReturn, null);

    }

    /**
     * Sanitize the description of the report
     * @param description
     * @return String
     */
    private String sanitizeDescription(String description) {
        // Rimuove i caratteri < > \ /
        String output = description.replaceAll("[<>\"/']", "");
        return output.equals("") ? "empty-message" : output;
    }


}
