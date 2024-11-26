package com.ecotrack.backend.service;

import com.ecotrack.backend.entity.TrashType;
import com.ecotrack.backend.entity.Trashcan;
import com.ecotrack.backend.entity.Zone;
import com.ecotrack.backend.repository.TrashTypeRepository;
import com.ecotrack.backend.repository.TrashcanRepository;
import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.rto.ErrorRTO;
import com.ecotrack.backend.rto.TrashcanRTO;
import com.ecotrack.backend.to.CreateTrashcanTO;
import com.ecotrack.backend.to.UpdateTrashcanTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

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

    public BaseResponseRTO updateTrashcan(Long trashcanId, UpdateTrashcanTO updateTrashcanTO) {

        Trashcan trashcan = trashcanRepository.findTrashcanById(trashcanId);

        if (ObjectUtils.isEmpty(trashcan)) {
            return new BaseResponseRTO(null, new ErrorRTO("Trashcan not found with id: " + trashcanId));
        }

        trashcan.setFillingLevel(updateTrashcanTO.getFillingLevel());
        trashcan.setBatteryLevel(updateTrashcanTO.getBatteryLevel());
        trashcan.setLastDetection(new Date(System.currentTimeMillis()));

        trashcanRepository.save(trashcan);

        return new BaseResponseRTO("Trashcan updated with id: " + trashcanId, null);
    }

    public BaseResponseRTO createTrashcan(CreateTrashcanTO createTrashcanTO) {

        TrashType trashType = trashTypeRepository.findTrashTypeById(createTrashcanTO.getTrashTypeId());
        Zone zone = zoneService.findZoneByCoordinate(createTrashcanTO.getLatitude(), createTrashcanTO.getLongitude());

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
            return new BaseResponseRTO(null, new ErrorRTO("No trashcans found"));
        }

        return new BaseResponseRTO(trashcans, null);

    }




    public BaseResponseRTO deleteTrashcan(long trashcanId) {

        Trashcan trashcan = trashcanRepository.findTrashcanById(trashcanId);

        if (ObjectUtils.isEmpty(trashcan)) {
            return new BaseResponseRTO(null, new ErrorRTO("Trashcan not found with id: " + trashcanId));
        }

        trashcanRepository.delete(trashcan);

        return new BaseResponseRTO("Trashcan deleted with id: " + trashcanId, null);
    }
}
