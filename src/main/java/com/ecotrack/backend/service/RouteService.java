package com.ecotrack.backend.service;

import com.ecotrack.backend.exception.trashcan.TrashcanNotFoundException;
import com.ecotrack.backend.repository.TrashcanRepository;
import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.rto.TrashcanRTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;

@Service
public class RouteService {

    @Autowired
    private TrashcanRepository trashcanRepository;

    //un metodo BaseResponseRTO per ottenere la lista di cassonetti in base al livello di riempimento, all'id della zona e al tipo di rifiuto
    public BaseResponseRTO getTrashcanListRoutebyFillingLevel(Long trashTypeId) {
        Long zoneId = 1L;
        List<TrashcanRTO> trashcans = trashcanRepository.findTrashcanRTOListByZoneAndFillingLevelAndTrashType(zoneId, trashTypeId);

        if (ObjectUtils.isEmpty(trashcans)) {
            throw new TrashcanNotFoundException("No trashcan found");
        }

        return new BaseResponseRTO(trashcans, null);

    }

    public BaseResponseRTO getTrashcanListRoutebyLowBatteryLevel(Long zoneId) {
        List<TrashcanRTO> trashcans = trashcanRepository.findTrashcanRTOListByLowBatteryLevel(zoneId);

        if (ObjectUtils.isEmpty(trashcans)) {
            throw new TrashcanNotFoundException("No trashcan found");
        }

        return new BaseResponseRTO(trashcans, null);

    }

}
