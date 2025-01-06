package com.ecotrack.backend.entity;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

/**
 * TrashType entity
 */
@Entity(name = "TrashType")
@Table(name = "trash_type")
@NoArgsConstructor
@Setter
public class TrashType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "description")
    private String description;

    @OneToMany(mappedBy = "trashType")
    private List<Trashcan> trashcans;

}
