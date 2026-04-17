package com.project.bioluminescencetracker.controller;

import com.project.bioluminescencetracker.dto.SightingRequest;
import com.project.bioluminescencetracker.dto.SightingResponse;
import com.project.bioluminescencetracker.service.SightingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sightings")
public class SightingController {

    private final SightingService sightingService;

    public SightingController(SightingService sightingService) {
        this.sightingService = sightingService;
    }

    @PostMapping
    public ResponseEntity<SightingResponse> createSighting(@Valid @RequestBody SightingRequest request) {
        SightingResponse response = sightingService.createSighting(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<SightingResponse>> getAllSightings() {
        return ResponseEntity.ok(sightingService.getAllSightings());
    }

    @GetMapping("/route/{routeName}")
    public ResponseEntity<List<SightingResponse>> getSightingByRoute(@PathVariable String routeName) {
        return ResponseEntity.ok(sightingService.getSightingByRoute(routeName));
    }
}
