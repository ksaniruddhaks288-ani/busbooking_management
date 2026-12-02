package com.example.busbooking.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "bus_routes")
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String source; // We use this to store the City Name

    @Column(nullable = false)
    private Integer distanceInKm;

    public Route() {}

    public Route(String source, Integer distanceInKm) {
        this.source = source;
        this.distanceInKm = distanceInKm;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public Integer getDistanceInKm() { return distanceInKm; }
    public void setDistanceInKm(Integer distanceInKm) { this.distanceInKm = distanceInKm; }
}