package com.project.bioluminescencetracker.service;

import com.project.bioluminescencetracker.dto.SightingRequest;
import com.project.bioluminescencetracker.dto.SightingResponse;
import com.project.bioluminescencetracker.model.Sighting;
import com.project.bioluminescencetracker.repository.SightingRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SightingService {

    private final SightingRepository sightingRepository;

    public SightingService(SightingRepository sightingRepository) {
        this.sightingRepository = sightingRepository;
    }

    public SightingResponse createSighting(SightingRequest request) {
        Sighting sighting = new Sighting();
        sighting.setRouteName(request.getRouteName());
        sighting.setIntensity(request.getIntensity());
        sighting.setGuideName(request.getGuideName());
        sighting.setTimestamp(request.getTimestamp() != null ? request.getTimestamp() : LocalDateTime.now());

        Sighting saved = sightingRepository.save(sighting);
        return SightingResponse.from(saved);
    }

    public List<SightingResponse> getAllSightings() {
        return sightingRepository.findAllByOrderByTimestampDesc()
                .stream()
                .map(SightingResponse::from)
                .toList();
    }

    public List<SightingResponse> getSightingByRoute(String routeName) {
        return sightingRepository.findByRouteNameOrderByTimestampDesc(routeName)
                .stream()
                .map(SightingResponse::from)
                .toList();
    }
}
