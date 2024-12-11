package com.ecotrack.backend.service;

import com.ecotrack.backend.entity.TrashType;
import com.ecotrack.backend.entity.Trashcan;
import com.ecotrack.backend.entity.Zone;
import com.ecotrack.backend.exception.trashcan.TrashcanNotFoundException;
import com.ecotrack.backend.exception.trashcan.TrashcanPartiallyNotFoundException;
import com.ecotrack.backend.exception.trashtype.TrashTypeNotFoundException;
import com.ecotrack.backend.exception.zone.ZoneNotFoundException;
import com.ecotrack.backend.repository.TrashTypeRepository;
import com.ecotrack.backend.repository.TrashcanRepository;
import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.rto.TrashcanRTO;
import com.ecotrack.backend.to.CreateTrashcanTO;
import com.ecotrack.backend.to.UpdateTrashcanTO;
import com.ecotrack.backend.validation.CheckErrors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class TrashcanService {

    @Autowired
    private TrashcanRepository trashcanRepository;

    @Autowired
    private TrashTypeRepository trashTypeRepository;

    @Autowired
    private ZoneService zoneService;

    @Autowired
    private CheckErrors checkErrors;

    public BaseResponseRTO updateTrashcan(Long trashcanId, UpdateTrashcanTO updateTrashcanTO) {

        Trashcan trashcan = trashcanRepository.findTrashcanById(trashcanId);

        if (ObjectUtils.isEmpty(trashcan)) {
            throw new TrashcanNotFoundException("Trashcan not found.");
        }

        trashcan.setFillingLevel(updateTrashcanTO.getFillingLevel());
        trashcan.setBatteryLevel(updateTrashcanTO.getBatteryLevel());
        trashcan.setLastDetection(new Date(System.currentTimeMillis()));

        trashcanRepository.save(trashcan);

        return new BaseResponseRTO("Trashcan updated with id: " + trashcanId, null);
    }


    public BaseResponseRTO updateTrashcanList(List<UpdateTrashcanTO> updateTrashcanTOList) {

        List<Long> foundTrashcansId = new ArrayList<>();

        for (UpdateTrashcanTO trashcanTO : updateTrashcanTOList) {

            if (!checkErrors.isValid(trashcanTO)) {
                continue;
            }

            Trashcan trashcan = trashcanRepository.findTrashcanById(trashcanTO.getTrashcanId());

            if (ObjectUtils.isEmpty(trashcan)) {
                continue;
            }

            if (trashcanTO.getBatteryLevel() < 10) {
                // TODO: send email to the admin of that zone but only if the last email was sent more than 3 days ago
            }

            foundTrashcansId.add(trashcanTO.getTrashcanId());
            trashcan.setFillingLevel(trashcanTO.getFillingLevel());
            trashcan.setBatteryLevel(trashcanTO.getBatteryLevel());
            trashcan.setLastDetection(new Date(System.currentTimeMillis()));

            trashcanRepository.save(trashcan);
        }

        // If all trashcans are not found
        if (foundTrashcansId.isEmpty()) {
            throw new TrashcanNotFoundException("Trashcans not found.");
        }

        // If some trashcans are not found (return 207 Multi-content status code)
        if (foundTrashcansId.size() != updateTrashcanTOList.size()) {
            StringBuilder foundTrashcansString = new StringBuilder();
            for (Long trashcanId : foundTrashcansId) {
                foundTrashcansString.append(trashcanId).append(", ");
            }
            throw new TrashcanPartiallyNotFoundException(
                    "The following trashcans have been updated: " +
                            foundTrashcansString.substring(0, foundTrashcansString.length() - 2) +
                            ". Some trashcan update requests are not valid."
            );
        }

        return new BaseResponseRTO("Trashcans correctly updated.", null);

    }

    public BaseResponseRTO createTrashcan(CreateTrashcanTO createTrashcanTO) {

        TrashType trashType = trashTypeRepository.findTrashTypeById(createTrashcanTO.getTrashTypeId());
        Zone zone = zoneService.findZoneByCoordinate(createTrashcanTO.getLatitude(), createTrashcanTO.getLongitude());

        if (ObjectUtils.isEmpty(trashType)) {
            throw new TrashTypeNotFoundException("Trashtype not valid.");
        }

        if (ObjectUtils.isEmpty(zone)) {
            throw new ZoneNotFoundException("The trashcan is outside of the Turin city.");
        }

        Trashcan trashcan = new Trashcan(
                createTrashcanTO.getLatitude(),
                createTrashcanTO.getLongitude(),
                trashType,
                zone
        );

        trashcanRepository.save(trashcan);

        return new BaseResponseRTO("Trashcan created with id: " + trashcan.getId() + " in zone: " + trashcan.getZone().getId(), null);
    }


    public BaseResponseRTO getTrashcanList() {

        List<TrashcanRTO> trashcans = trashcanRepository.findTrashcanRTOList();

        if (ObjectUtils.isEmpty(trashcans)) {
            throw new TrashcanNotFoundException("No trashcan found");
        }

        return new BaseResponseRTO(trashcans, null);

    }

    public BaseResponseRTO getTrashcanListByTrashType(Long trashTypeId) {
        Long zoneId = 1L;
        List<TrashcanRTO> trashcans = trashcanRepository.findTrashcanRTOListByTrashType(zoneId, trashTypeId);

        if (ObjectUtils.isEmpty(trashcans)) {
            throw new TrashcanNotFoundException("No trashcan found");
        }

        return new BaseResponseRTO(trashcans, null);

    }


    public BaseResponseRTO deleteTrashcan(Long trashcanId) {

        Trashcan trashcan = trashcanRepository.findTrashcanById(trashcanId);

        if (ObjectUtils.isEmpty(trashcan)) {
            throw new TrashcanNotFoundException("Trashcan not found.");
        }

        trashcanRepository.delete(trashcan);

        return new BaseResponseRTO("Trashcan deleted with id: " + trashcanId + ".", null);
    }


}
