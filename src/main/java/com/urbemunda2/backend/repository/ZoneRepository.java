package com.urbemunda2.backend.repository;

import com.urbemunda2.backend.entity.Zone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ZoneRepository extends JpaRepository<Zone, Long> {

    @Query("SELECT new com.urbemunda2.backend.entity.Zone(z.id, z.description, z.coordinates) FROM Zone z")
    List<List<Double>> findZoneList();

}
