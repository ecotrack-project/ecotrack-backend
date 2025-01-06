package com.ecotrack.backend.service;

import com.ecotrack.backend.entity.Zone;
import com.ecotrack.backend.repository.ZoneRepository;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ZoneService {

    @Autowired
    private ZoneRepository zoneRepository;

    /**
     * Find zone by coordinate
     * @param latitude
     * @param longitude
     * @return Zone
     */
    public Zone findZoneByCoordinate(Double latitude, Double longitude) {

        List<Zone> zones = zoneRepository.findAll();
        for (Zone zone : zones) {
            if (pointInZone(latitude, longitude, zone.getPolygon())) {
                return zone;
            }
        }
        return null;

    }

    /**
     * Check if point is in zone
     * @param latitude
     * @param longitude
     * @param polygon
     * @return boolean
     */
    public boolean pointInZone(Double latitude, Double longitude, Polygon polygon) {

        GeometryFactory geometryFactory = new GeometryFactory();
        Coordinate pointCoordinate = new Coordinate(longitude, latitude);
        Point point = geometryFactory.createPoint(pointCoordinate);

        return polygon.contains(point);
    }
}
