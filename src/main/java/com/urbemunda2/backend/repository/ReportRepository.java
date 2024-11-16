package com.urbemunda2.backend.repository;

import com.urbemunda2.backend.entity.Report;
import com.urbemunda2.backend.rto.ReportRTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {

    @Query("SELECT new com.urbemunda2.backend.rto.ReportRTO(r.userEmail, r.trashcan.id, r.description) FROM Report r")
    List<ReportRTO> findReportList();

}
