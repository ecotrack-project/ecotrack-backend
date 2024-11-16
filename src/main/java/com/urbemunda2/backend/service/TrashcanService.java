package com.urbemunda2.backend.service;

import com.urbemunda2.backend.entity.Trashcan;
import com.urbemunda2.backend.repository.TrashTypeRepository;
import com.urbemunda2.backend.repository.TrashcanRepository;
import com.urbemunda2.backend.rto.BaseResponseRTO;
import com.urbemunda2.backend.rto.ErrorRTO;
import com.urbemunda2.backend.rto.TrashcanRTO;
import com.urbemunda2.backend.to.CreateTrashcanTO;
import com.urbemunda2.backend.to.UpdateTrashcanTO;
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

        Trashcan trashcan = new Trashcan(
                createTrashcanTO.getLatitude(),
                createTrashcanTO.getLongitude(),
                trashTypeRepository.findTrashTypeById(createTrashcanTO.getTrashTypeId())
        );

        trashcanRepository.save(trashcan);

        return new BaseResponseRTO("Trashcan created with id: " + trashcan.getId(), null);
    }

    public BaseResponseRTO getTrashcanList() {

        List<TrashcanRTO> trashcans = trashcanRepository.findTrashcanList();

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
