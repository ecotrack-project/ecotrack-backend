package com.ecotrack.backend.entity;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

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
    private List<Coordinate> pointsList;

    @OneToMany(mappedBy = "zone")
    private List<Admin> admins;

    @OneToMany(mappedBy = "zone")
    private List<Trashcan> trashcans;

    public Zone(String description, String pointsString) {
        this.description = description;
        this.pointsString = pointsString;
        this.pointsList = deserializePoints(pointsString);
    }

    public List<Coordinate> getPointsList() {
        return deserializePoints(pointsString);
    }

    public void setPointsString(List<Coordinate> pointsList) {
        this.pointsList = pointsList;
        this.pointsString = serializePoints(pointsList);
    }

    private List<Coordinate> deserializePoints(String pointsJson) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            return objectMapper.readValue(pointsJson, new TypeReference<List<Coordinate>>() {});
        } catch (IOException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    private String serializePoints(List<Coordinate> pointsList) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            return objectMapper.writeValueAsString(pointsList);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
