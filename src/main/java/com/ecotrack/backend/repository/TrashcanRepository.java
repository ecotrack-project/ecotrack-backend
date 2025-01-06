package com.ecotrack.backend.repository;

import com.ecotrack.backend.entity.Trashcan;
import com.ecotrack.backend.rto.TrashcanRTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrashcanRepository extends JpaRepository<Trashcan, Long> {

    /**
     * Find trashcan by id
     * @param trashcanId
     * @return Trashcan
     */
    @Query("SELECT t FROM Trashcan t WHERE t.id = :trashcanId")
    Trashcan findTrashcanById(Long trashcanId);

    /**
     * Find trashcan list
     * @return List<TrashcanRTO>
     */
    @Query("SELECT new com.ecotrack.backend.rto.TrashcanRTO(t.id, t.latitude, t.longitude, t.fillingLevel, t.batteryLevel, s.description)" +
            "FROM Trashcan t JOIN t.trashType s")
    List<TrashcanRTO> findTrashcanRTOList();

    /**
     * Find trashcan list by zone id
     * @param zoneId
     * @return List<TrashcanRTO>
     */
    @Query("SELECT new com.ecotrack.backend.rto.TrashcanRTO(t.id, t.latitude, t.longitude, t.fillingLevel, t.batteryLevel, s.description)" +
            "FROM Trashcan t JOIN t.trashType s JOIN t.zone z " +
            "WHERE z.id = :zoneId AND t.batteryLevel <= 20")
    List<TrashcanRTO> findTrashcanRTOListByLowBatteryLevel(Long zoneId);

    /**
     * Find trashcan list by zone id
     * @param zoneId
     * @param trashTypeId
     * @return List<TrashcanRTO>
     */
    @Query("SELECT new com.ecotrack.backend.rto.TrashcanRTO(t.id, t.latitude, t.longitude, t.fillingLevel, t.batteryLevel, s.description)" +
            "FROM Trashcan t JOIN t.trashType s JOIN t.zone z " +
            "WHERE z.id = :zoneId AND t.fillingLevel >= 70 AND s.id = :trashTypeId")
    List<TrashcanRTO> findTrashcanRTOListByZoneAndFillingLevelAndTrashType(Long zoneId, Long trashTypeId);

    /**
     * Find trashcan list by zone id
     * @param zoneId
     * @param trashTypeId
     * @return List<TrashcanRTO>
     */
    @Query("SELECT new com.ecotrack.backend.rto.TrashcanRTO(t.id, t.latitude, t.longitude, t.fillingLevel, t.batteryLevel, s.description)" +
            "FROM Trashcan t JOIN t.trashType s JOIN t.zone z " +
            "WHERE z.id = :zoneId AND s.id = :trashTypeId")
    List<TrashcanRTO> findTrashcanRTOListByTrashType(Long zoneId, Long trashTypeId);

    /**
     * Find all trashcans
     * @return List<Trashcan>
     */
    @Query("SELECT t FROM Trashcan t")
    List<Trashcan> findAllTrashcans();

    /**
     * Find trashcan list by admin id
     * @param idAdmin
     * @return List<TrashcanRTO>
     */
    @Query("SELECT new com.ecotrack.backend.rto.TrashcanRTO(t.id, t.latitude, t.longitude, t.fillingLevel, t.batteryLevel, s.description)" +
            "FROM Trashcan t JOIN t.trashType s JOIN t.zone z RIGHT JOIN z.admins a " +
            "WHERE a.id = :idAdmin")
    List<TrashcanRTO> findTrashcanRTOListByAdminId(Long idAdmin);
}
