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

    public Zone findZoneByCoordinate(double latitude, double longitude) {

        List<Zone> zones = zoneRepository.findAll();
        for (Zone zone : zones) {
            if (pointInZone(latitude, longitude, zone.getPolygon())) {
                return zone;
            }
        }
        return null;

    }

    public boolean pointInZone(double latitude, double longitude, Polygon polygon) {

        GeometryFactory geometryFactory = new GeometryFactory();
        Coordinate pointCoordinate = new Coordinate(latitude, longitude);
        Point point = geometryFactory.createPoint(pointCoordinate);

        return polygon.contains(point);
    }
}
