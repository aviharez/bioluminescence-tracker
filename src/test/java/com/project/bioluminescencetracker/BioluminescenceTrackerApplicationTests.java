package com.project.bioluminescencetracker;

import com.project.bioluminescencetracker.dto.SightingRequest;
import com.project.bioluminescencetracker.dto.SightingResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class BioluminescenceTrackerApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void contextLoads() {
    }

    @Test
    void createSighting_validPayload_returns201() throws Exception {
        SightingRequest request = new SightingRequest();
        request.setRouteName("The Mangroves");
        request.setIntensity(4);
        request.setTimestamp(LocalDateTime.of(2026, 4, 15, 21, 0));
        request.setGuideName("Marco Reyes");

        mockMvc.perform(post("/api/sightings")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.sightingId").isNotEmpty())
                .andExpect(jsonPath("$.routeName").value("The Mangroves"))
                .andExpect(jsonPath("$.intensity").value(4))
                .andExpect(jsonPath("$.guideName").value("Marco Reyes"));
    }

    @Test
    void createSighting_intensityGlowTooHigh_returns400() throws Exception {
        SightingRequest request = new SightingRequest();
        request.setRouteName("Heron Cove");
        request.setIntensity(6);
        request.setGuideName("sara Kim");

        mockMvc.perform(post("/api/sightings")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.details.intensity").value("Intensity must be at most 5"));
    }

    @Test
    void createSighting_intensityTooLow_returns400() throws Exception {
        SightingRequest request = new SightingRequest();
        request.setRouteName("Starfish Point");
        request.setIntensity(0);
        request.setGuideName("Sara Kim");

        mockMvc.perform(post("/api/sightings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.details.intensity").value("Intensity must be at least 1"));
    }

    @Test
    void createSighting_invalidRoute_returns400() throws Exception {
        SightingRequest request = new SightingRequest();
        request.setRouteName("Unknown Route");
        request.setIntensity(3);
        request.setGuideName("Marco Reyes");

        mockMvc.perform(post("/api/sightings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getAllSightings_returns200() throws Exception {
        mockMvc.perform(get("/api/sightings"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void getSightingsByRoute_validRoute_returns200() throws Exception {
        mockMvc.perform(get("/api/sightings/route/Heron Cove"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

}
