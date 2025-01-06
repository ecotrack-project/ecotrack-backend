package com.ecotrack.backend.repository;

import com.ecotrack.backend.entity.Zone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface ZoneRepository extends JpaRepository<Zone, Long> {

    /**
     * Find zone by id
     * @param zoneId
     * @return Zone
     */
    @Query("SELECT z FROM Zone z WHERE z.id = :zoneId")
    Zone findZoneById(@Param("zoneId") Long zoneId);

}
