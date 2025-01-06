package com.ecotrack.backend.repository;

import com.ecotrack.backend.entity.TrashType;
import com.ecotrack.backend.rto.TrashTypeRTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrashTypeRepository extends JpaRepository<TrashType, Long> {

    /**
     * Find trash type by id
     * @param trashTypeId
     * @return TrashType
     */
    @Query("SELECT t " +
            "FROM TrashType t " +
            "WHERE t.id = :trashTypeId")
    TrashType findTrashTypeById(Long trashTypeId);

    /**
     * Find trash type by description
     * @param trashTypeDescription
     * @return TrashType
     */
    @Query("SELECT t " +
            "FROM TrashType t " +
            "WHERE t.description = :trashTypeDescription")
    TrashType findTrashTypeByDescription(String trashTypeDescription);

    /**
     * Find trash type list
     * @return List<TrashTypeRTO>
     */
    @Query("SELECT new com.ecotrack.backend.rto.TrashTypeRTO(t.id, t.description) " +
            "FROM TrashType t")
    List<TrashTypeRTO> findTrashTypeRTOList();
}
