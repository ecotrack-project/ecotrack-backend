package com.ecotrack.backend.repository;

import com.ecotrack.backend.entity.TrashType;
import com.ecotrack.backend.rto.TrashTypeRTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrashTypeRepository extends JpaRepository<TrashType, Long> {

    @Query("SELECT t " +
            "FROM TrashType t " +
            "WHERE t.id = :trashTypeId")
    TrashType findTrashTypeById(long trashTypeId);

    @Query("SELECT t " +
            "FROM TrashType t " +
            "WHERE t.description = :trashTypeDescription")
    TrashType findTrashTypeByDescription(String trashTypeDescription);

    @Query("SELECT new com.ecotrack.backend.rto.TrashTypeRTO(t.id, t.description) " +
            "FROM TrashType t")
    List<TrashTypeRTO> findTrashTypeRTOList();
}
