package com.urbemunda2.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity(name = "Report")
@Table(name = "report")
@NoArgsConstructor
@Setter
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_email")
    @NotNull
    private String userEmail;

    @Column(name = "description")
    @NotNull
    private String description;

    @ManyToOne
    @JoinColumn(name = "trashcan_id", referencedColumnName = "id")
    private Trashcan trashcan;

}
