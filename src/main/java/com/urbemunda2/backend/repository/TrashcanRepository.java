package com.urbemunda2.backend.repository;

import com.urbemunda2.backend.entity.Trashcan;
import com.urbemunda2.backend.rto.TrashcanRTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrashcanRepository extends JpaRepository<Trashcan, Long> {

    @Query("SELECT t FROM Trashcan t WHERE t.id = :trashcanId")
    Trashcan findTrashcanById(long trashcanId);

    @Query("SELECT new com.urbemunda2.backend.rto.TrashcanRTO(t.latitude, t.longitude, t.fillingLevel, t.batteryLevel, s.description) FROM Trashcan t JOIN t.trashType s")
    List<TrashcanRTO> findTrashcanList();
}
