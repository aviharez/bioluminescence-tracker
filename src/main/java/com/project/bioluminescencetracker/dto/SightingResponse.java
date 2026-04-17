package com.project.bioluminescencetracker.dto;

import com.project.bioluminescencetracker.model.Sighting;

import java.time.LocalDateTime;
import java.util.UUID;

public class SightingResponse {

    private UUID sightingId;
    private String routeName;
    private Integer intensity;
    private LocalDateTime timestamp;
    private String guideName;

    public SightingResponse() { }

    public static SightingResponse from(Sighting sighting) {
        SightingResponse response = new SightingResponse();
        response.setSightingId(sighting.getSightingId());
        response.setRouteName(sighting.getRouteName());
        response.setIntensity(sighting.getIntensity());
        response.setTimestamp(sighting.getTimestamp());
        response.setGuideName(sighting.getGuideName());
        return response;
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
