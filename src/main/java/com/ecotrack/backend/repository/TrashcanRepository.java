package com.ecotrack.backend.repository;

import com.ecotrack.backend.entity.Trashcan;
import com.ecotrack.backend.rto.TrashcanRTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrashcanRepository extends JpaRepository<Trashcan, Long> {

    @Query("SELECT t FROM Trashcan t WHERE t.id = :trashcanId")
    Trashcan findTrashcanById(long trashcanId);

    @Query("SELECT new com.ecotrack.backend.rto.TrashcanRTO(t.id, t.latitude, t.longitude, t.fillingLevel, t.batteryLevel, s.description)" +
            "FROM Trashcan t JOIN t.trashType s")
    List<TrashcanRTO> findTrashcanRTOList();
}
