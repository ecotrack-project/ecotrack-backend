package com.urbemunda2.backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "zone")
@AllArgsConstructor
@NoArgsConstructor
public class Zone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "description")
    private String description;

    @ElementCollection
    @CollectionTable(name = "coordinates", joinColumns = @JoinColumn(name = "zone_id"))
    @Column(name = "coordinate")
    private List<Double> coordinates;


}
