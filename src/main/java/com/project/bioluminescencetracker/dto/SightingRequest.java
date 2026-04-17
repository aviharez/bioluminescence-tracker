package com.project.bioluminescencetracker.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public class SightingRequest {

    @NotBlank(message = "Route name is required")
    @Pattern(
            regexp = "The Mangroves|Heron Cove|Starfish Point",
            message = "Route name must be one of: 'The Mangroves', 'Heron Cove', or 'Starfish Point'"
    )
    private String routeName;

    @NotNull(message = "Intensity is required")
    @Min(value = 1, message = "Intensity must be at least 1")
    @Max(value = 5, message = "Intensity must be at most 5")
    private Integer intensity;

    private LocalDateTime timestamp;

    @NotBlank(message = "Guide name is required")
    private String guideName;

    public SightingRequest() { }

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
