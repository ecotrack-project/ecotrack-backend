package com.urbemunda2.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity(name = "TrashType")
@Table(name = "trash_type")
@NoArgsConstructor
@Setter
public class TrashType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "description")
    @NotNull
    private String description;

    @OneToMany(mappedBy = "trashType")
    private List<Trashcan> trashcans;

}
