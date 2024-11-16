package com.ecotrack.backend.service;

import com.ecotrack.backend.repository.TrashTypeRepository;
import com.ecotrack.backend.entity.TrashType;
import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.rto.ErrorRTO;
import com.ecotrack.backend.rto.TrashTypeRTO;
import com.ecotrack.backend.to.CreateTrashTypeTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;

@Service
public class TrashTypeService {

    @Autowired
    private TrashTypeRepository trashTypeRepository;

    public BaseResponseRTO createTrashType(CreateTrashTypeTO createTrashTypeTO) {

        // Check if trash type already exists
        TrashType trashTypeExisting = trashTypeRepository.findTrashTypeByDescription(createTrashTypeTO.getTrashTypeDescription());
        if (trashTypeExisting != null) {
            return new BaseResponseRTO(null, new ErrorRTO("TrashType already exists: " + createTrashTypeTO.getTrashTypeDescription()));
        }

        TrashType trashType = new TrashType();
        trashType.setDescription(createTrashTypeTO.getTrashTypeDescription());
        trashTypeRepository.save(trashType);

        return new BaseResponseRTO("TrashType created: " + createTrashTypeTO.getTrashTypeDescription(), null);

    }

    public BaseResponseRTO deleteTrashType(CreateTrashTypeTO createTrashTypeTO) {

        // Check if trash type exists
        TrashType trashTypeExisting = trashTypeRepository.findTrashTypeByDescription(createTrashTypeTO.getTrashTypeDescription());
        if (trashTypeExisting == null) {
            return new BaseResponseRTO(null, new ErrorRTO("Trash type does not exist: " + createTrashTypeTO.getTrashTypeDescription()));
        }

        trashTypeRepository.delete(trashTypeExisting);

        return new BaseResponseRTO("TrashType deleted: " + createTrashTypeTO.getTrashTypeDescription(), null);
    }

    public BaseResponseRTO getTrashTypeList() {
        List<TrashTypeRTO> trashTypeRTOList = trashTypeRepository.findTrashTypeRTOList();

        if (ObjectUtils.isEmpty(trashTypeRTOList)) {
            return new BaseResponseRTO(null, new ErrorRTO("No trash types found"));
        }
        return new BaseResponseRTO(trashTypeRTOList, null);

    }
}
