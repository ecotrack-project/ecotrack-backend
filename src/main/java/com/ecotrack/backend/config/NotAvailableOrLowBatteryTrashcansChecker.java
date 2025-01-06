package com.ecotrack.backend.config;

import com.ecotrack.backend.entity.Admin;
import com.ecotrack.backend.entity.Trashcan;
import com.ecotrack.backend.producer.MessageProducer;
import com.ecotrack.backend.repository.AdminRepository;
import com.ecotrack.backend.repository.TrashcanRepository;
import com.ecotrack.backend.to.MailTO;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.UncategorizedJmsException;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@EnableScheduling
@Service
public class NotAvailableOrLowBatteryTrashcansChecker {

    @Autowired
    private TrashcanRepository trashcanRepository;

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private MessageProducer messageProducer;

    /**
     * Checks for trashcans that have not been updated in the last 24 hours or have low battery and sends an email to the admins
     */
    @Scheduled(fixedRate = 86400000) // 1 day
    public void checkNotAvailableOrLowBatteryTrashcans() {

        System.out.println("Checking for not available or low battery trashcans");
        List<Trashcan> trashcans = trashcanRepository.findAllTrashcans();

        for (Trashcan trashcan : trashcans) {

            // If the trashcan has been updated in the last 24 hours, skip it
            // Checks if 1 day ago is before the last detection and if not, sends an email to the admins
            if (!Instant.now().minus(1, ChronoUnit.DAYS).isBefore(trashcan.getLastDetection().toInstant())) {

                System.out.println("Trashcan " + trashcan.getId() + " not available");

                List<Admin> admins = adminRepository.findAdminListByTrashcanId(trashcan.getId());

                for (Admin admin : admins) {
                    MailTO mailTO = new MailTO(
                            admin.getEmail(),
                            "Trashcan not available",
                            "Trashcan with id " + trashcan.getId() +
                                    " is not available, since it has not been updated for 1 day. " +
                                    "Click here to view it on Google Maps: https://www.google.com/maps?q=" + trashcan.getLatitude() + "," + trashcan.getLongitude()
                    );

                    System.out.println("Sending email to " + admin.getEmail() + " for trashcan " + trashcan.getId() + " not available");

                    try {
                        messageProducer.sendMessage(mailTO);
                    } catch (JsonProcessingException | UncategorizedJmsException ignored) {
                    }
                }
            }

            // Check if the battery is below 10% and email the admins
            if (trashcan.getBatteryLevel() < 10) {

                System.out.println("Trashcan " + trashcan.getId() + " battery low");

                List<Admin> admins = adminRepository.findAdminListByTrashcanId(trashcan.getId());

                for (Admin admin : admins) {
                    MailTO mailTO = new MailTO(
                            admin.getEmail(),
                            "Trashcan battery low",
                            "Trashcan with id " + trashcan.getId() +
                                    " has a battery level of " + trashcan.getBatteryLevel() + "%. " +
                                    "Click here to view it on Google Maps: https://www.google.com/maps?q=" + trashcan.getLatitude() + "," + trashcan.getLongitude()
                    );

                    System.out.println("Sending email to " + admin.getEmail() + " for trashcan " + trashcan.getId() + " battery low");

                    try {
                        messageProducer.sendMessage(mailTO);
                    } catch (JsonProcessingException | UncategorizedJmsException ignored) {
                    }
                }
            }

        }

    }

}
