package com.ecotrack.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Entity(name = "Trashcan")
@Table(name = "trashcan")
@NoArgsConstructor
@Setter
@Getter
public class Trashcan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "latitude")
    @NotNull
    private double latitude;

    @Column(name = "longitude")
    @NotNull
    private double longitude;

    @NotNull
    @Column(name = "filling_level")
    private int fillingLevel;

    @NotNull
    @Column(name = "battery_level")
    private int batteryLevel;

    @NotNull
    @Column(name = "last_detection")
    private Date lastDetection;

    @NotNull
    @Column(name = "last_notified")
    private Date lastNotified;

    @NotNull
    @Column(name = "do_not_notify")
    private boolean doNotNotify;

    @ManyToOne
    @JoinColumn(name = "trash_type", referencedColumnName = "id")
    private TrashType trashType;

    @ManyToOne
    @JoinColumn(name = "zone_id", referencedColumnName = "id")
    private Zone zone;

    @OneToMany(mappedBy = "trashcan")
    private List<Report> reports;

    public Trashcan(double latitude, double longitude, TrashType trashType, Zone zone) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.fillingLevel = 100;
        this.batteryLevel = 100;
        this.lastDetection = new Date(System.currentTimeMillis());
        this.lastNotified = new Date(0);
        this.doNotNotify = false;
        this.trashType = trashType;
        this.zone = zone;
    }

}
