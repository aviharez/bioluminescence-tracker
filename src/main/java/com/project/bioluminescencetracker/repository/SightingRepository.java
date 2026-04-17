package com.project.bioluminescencetracker.repository;

import com.project.bioluminescencetracker.model.Sighting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SightingRepository extends JpaRepository<Sighting, UUID> {

    List<Sighting> findByRouteNameOrderByTimestampDesc(String routeName);

    List<Sighting> findAllByOrderByTimestampDesc();
}
