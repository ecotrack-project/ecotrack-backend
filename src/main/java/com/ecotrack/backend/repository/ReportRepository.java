package com.ecotrack.backend.repository;

import com.ecotrack.backend.entity.Report;
import com.ecotrack.backend.rto.ReportRTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {

    /**
     * Find report list by admin id
     * @param idAdmin
     * @return
     */
    @Query("SELECT new com.ecotrack.backend.rto.ReportRTO(r.userEmail, r.trashcan.id, r.description) " +
            "FROM Report r JOIN r.trashcan t JOIN t.zone z JOIN z.admins a " +
            "WHERE a.id = :idAdmin")
    List<ReportRTO> findReportListByAdminId(Long idAdmin);

}
