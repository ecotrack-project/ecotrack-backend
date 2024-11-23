package com.ecotrack.backend.service;

import com.ecotrack.backend.entity.Zone;
import com.ecotrack.backend.repository.ZoneRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ZoneService {

    @Autowired
    private ZoneRepository zoneRepository;

    public Zone findZoneByCoordinate(double latitude, double longitude) {

        // TODO: find an algorithm that finds the zone by the given coordinates
        return null;

    }
}
