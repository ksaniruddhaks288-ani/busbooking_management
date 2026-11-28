package com.example.busbooking.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "bus_routes")
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String source;
    private String destination;
    private Integer distanceInKm;
    private Double farePerKm;

    // Constructors
    public Route() {}

    public Route(String source, String destination, Integer distanceInKm, Double farePerKm) {
        this.source = source;
        this.destination = destination;
        this.distanceInKm = distanceInKm;
        this.farePerKm = farePerKm;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public Integer getDistanceInKm() { return distanceInKm; }
    public void setDistanceInKm(Integer distanceInKm) { this.distanceInKm = distanceInKm; }

    public Double getFarePerKm() { return farePerKm; }
    public void setFarePerKm(Double farePerKm) { this.farePerKm = farePerKm; }
}