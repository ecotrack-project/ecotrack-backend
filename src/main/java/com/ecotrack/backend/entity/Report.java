package com.ecotrack.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Report entity
 */
@Entity(name = "Report")
@Table(name = "report")
@NoArgsConstructor
@Setter
@Getter
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_email")
    private String userEmail;

    @Column(name = "description")
    private String description;

    @ManyToOne
    @JoinColumn(name = "trashcan_id", referencedColumnName = "id")
    private Trashcan trashcan;

}
