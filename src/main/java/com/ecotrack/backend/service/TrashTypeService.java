package com.ecotrack.backend.service;

import com.ecotrack.backend.entity.TrashType;
import com.ecotrack.backend.exception.trashtype.TrashTypeAlreadyExistsException;
import com.ecotrack.backend.exception.trashtype.TrashTypeNotFoundException;
import com.ecotrack.backend.repository.TrashTypeRepository;
import com.ecotrack.backend.rto.BaseResponseRTO;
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

    /**
     * Create trash type
     * @param createTrashTypeTO
     * @return BaseResponseRTO
     */
    public BaseResponseRTO createTrashType(CreateTrashTypeTO createTrashTypeTO) {

        // Check if trash type already exists
        TrashType trashTypeExisting = trashTypeRepository.findTrashTypeByDescription(createTrashTypeTO.getTrashTypeDescription());
        if (trashTypeExisting != null) {
            throw new TrashTypeAlreadyExistsException("TrashType already exists: " + createTrashTypeTO.getTrashTypeDescription());
        }

        TrashType trashType = new TrashType();
        trashType.setDescription(createTrashTypeTO.getTrashTypeDescription());
        trashTypeRepository.save(trashType);

        return new BaseResponseRTO("TrashType created: " + createTrashTypeTO.getTrashTypeDescription(), null);

    }

    /**
     * Delete trash type by id
     * @param trashtypeId
     * @return BaseResponseRTO
     */
    public BaseResponseRTO deleteTrashType(Long trashtypeId) {

        // Check if trash type exists
        TrashType trashTypeExisting = trashTypeRepository.findTrashTypeById(trashtypeId);
        if (trashTypeExisting == null) {
            throw new TrashTypeNotFoundException("TrashType not found");
        }

        trashTypeRepository.delete(trashTypeExisting);

        return new BaseResponseRTO("TrashType deleted", null);
    }

    /**
     * Get trash type list
     * @return BaseResponseRTO
     */
    public BaseResponseRTO getTrashTypeList() {

        List<TrashTypeRTO> trashTypeRTOList = trashTypeRepository.findTrashTypeRTOList();
        if (ObjectUtils.isEmpty(trashTypeRTOList)) {
            throw new TrashTypeNotFoundException("TrashType list not found");
        }

        return new BaseResponseRTO(trashTypeRTOList, null);

    }
}
