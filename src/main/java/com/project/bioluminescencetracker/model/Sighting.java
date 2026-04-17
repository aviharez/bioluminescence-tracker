package com.project.bioluminescencetracker.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "sightings")
public class Sighting {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "sighting_id", updatable = false, nullable = false)
    private UUID sightingId;

    @NotBlank(message = "Route name is required")
    @Pattern(
            regexp = "The Mangroves|Heron Cove|Starfish Point",
            message = "Route name must be one of: 'The Mangrove', 'Heron Cove', or 'Starfish Point'"
    )
    @Column(name = "route_name", nullable = false)
    private String routeName;

    @NotNull(message = "Intensity is required")
    @Min(value = 1, message = "Intensity must at least 1")
    @Max(value = 5, message = "Intensity must be at most 5")
    @Column(name = "intensity", nullable = false)
    private Integer intensity;

    @Column(name = "sighted_at", nullable = false)
    private LocalDateTime timestamp;

    @NotBlank(message = "Guide name is required")
    @Column(name = "guide_name", nullable = false)
    private String guideName;

    public Sighting() { }

    public Sighting(String routeName, Integer intensity, LocalDateTime timestamp, String guideName) {
        this.routeName = routeName;
        this.intensity = intensity;
        this.timestamp = timestamp;
        this.guideName = guideName;
    }

    public UUID getSightingId() {
        return sightingId;
    }

    public void setSightingId(UUID sightingId) {
        this.sightingId = sightingId;
    }

    public String getRouteName() {
        return routeName;
    }

    public void setRouteName(String routeName) {
        this.routeName = routeName;
    }

    public Integer getIntensity() {
        return intensity;
    }

    public void setIntensity(Integer intensity) {
        this.intensity = intensity;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getGuideName() {
        return guideName;
    }

    public void setGuideName(String guideName) {
        this.guideName = guideName;
    }
}
