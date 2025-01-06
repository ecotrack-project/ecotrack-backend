package com.ecotrack.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.io.ParseException;
import org.locationtech.jts.io.WKTReader;

import java.util.List;

/**
 * Zone entity
 */
@Entity
@Table(name = "zone")
@NoArgsConstructor
@Getter
@Setter
public class Zone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "description")
    private String description;

    @Column(name = "points_string", length = 2000)
    private String pointsString;

    @Transient
    private Polygon polygon;

    @OneToMany(mappedBy = "zone")
    private List<Admin> admins;

    @OneToMany(mappedBy = "zone")
    private List<Trashcan> trashcans;

    /**
     * Get the list of points
     * @return Polygon
     */
    public Polygon getPointsList() {
        return deserializePoints(pointsString);
    }

    /**
     * Set the list of points
     * @param pointsJson Polygon
     */
    private Polygon deserializePoints(String pointsJson) {

        GeometryFactory geometryFactory = new GeometryFactory();
        WKTReader wktReader = new WKTReader(geometryFactory);
        Geometry geometry = null;
        try {
            geometry = wktReader.read(pointsJson);
        } catch (ParseException e) {
            return null;
        }
        return geometryFactory.createPolygon(geometry.getCoordinates());
    }

    @PostLoad
    private void initializePolygon() {
        if (pointsString != null && !pointsString.isEmpty()) {
            this.polygon = deserializePoints(pointsString);
        }
    }


    private String serializePoints(Polygon pointsList) {
        return pointsList.toText();
    }
}
