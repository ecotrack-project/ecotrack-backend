package com.ecotrack.backend.entity;


import jakarta.persistence.*;

import java.util.Date;

/**
 * Notification entity
 */
@Entity(name = "Notification")
@Table(name = "notification")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "time")
    private Date time;

    @Column(name = "description")
    private String description;

    @ManyToOne
    @JoinColumn(name = "admin_id", referencedColumnName = "id")
    private Admin admin;

}
