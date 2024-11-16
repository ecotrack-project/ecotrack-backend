package com.urbemunda2.backend.service;

import com.urbemunda2.backend.entity.TrashType;
import com.urbemunda2.backend.repository.TrashTypeRepository;
import com.urbemunda2.backend.rto.BaseResponseRTO;
import com.urbemunda2.backend.rto.ErrorRTO;
import com.urbemunda2.backend.rto.TrashTypeRTO;
import com.urbemunda2.backend.to.CreateTrashTypeTO;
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
