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
import com.ecotrack.backend.repository.ZoneRepository;
import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.rto.TrashcanRTO;
import com.ecotrack.backend.to.CreateTrashcanTO;
import com.ecotrack.backend.to.UpdateTrashcanTO;
import com.ecotrack.backend.validation.CheckErrors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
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
    private ZoneRepository zoneRepository;

    @Autowired
    private ZoneService zoneService;

    @Autowired
    private CheckErrors checkErrors;

    /**
     * Update trashcan list
     * @param updateTrashcanTOList
     * @return BaseResponseRTO
     */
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

    /**
     * Create a new trashcan
     * @param createTrashcanTO
     * @return BaseResponseRTO
     */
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

    /**
     * Get trashcan list
     * @return BaseResponseRTO
     */
    public BaseResponseRTO getTrashcanList() {

        if (this.userIsAuthenticated()) {

            UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            List<TrashcanRTO> trashcans = trashcanRepository.findTrashcanRTOListByAdminId(userDetails.getIdAdmin());

            if (ObjectUtils.isEmpty(trashcans)) {
                throw new TrashcanNotFoundException("No trashcan in this zone found.");
            }

            return new BaseResponseRTO(trashcans, null);
        }

        List<TrashcanRTO> trashcans = trashcanRepository.findTrashcanRTOList();

        if (ObjectUtils.isEmpty(trashcans)) {
            throw new TrashcanNotFoundException("No trashcan found.");
        }

        return new BaseResponseRTO(trashcans, null);

    }

    /**
     * Get trashcan list by trash type
     * @param trashTypeId
     * @return BaseResponseRTO
     */
    public BaseResponseRTO getTrashcanListByTrashType(Long trashTypeId) {
        Long zoneId = 1L;
        List<TrashcanRTO> trashcans = trashcanRepository.findTrashcanRTOListByTrashType(zoneId, trashTypeId);

        if (ObjectUtils.isEmpty(trashcans)) {
            throw new TrashcanNotFoundException("No trashcan found");
        }

        return new BaseResponseRTO(trashcans, null);

    }

    /**
     * Delete a trashcan by id
     * @param trashcanId
     * @return
     */
    public BaseResponseRTO deleteTrashcan(Long trashcanId) {

        Trashcan trashcan = trashcanRepository.findTrashcanById(trashcanId);

        if (ObjectUtils.isEmpty(trashcan)) {
            throw new TrashcanNotFoundException("Trashcan not found.");
        }

        trashcanRepository.delete(trashcan);

        return new BaseResponseRTO("Trashcan deleted with id: " + trashcanId + ".", null);
    }

    /**
     * Check if the user is authenticated
     * @return boolean
     */
    private boolean userIsAuthenticated() {
        return SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof UserDetailsImpl;
    }

}
