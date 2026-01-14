package com.example.dronepizza.repository;

import com.example.dronepizza.entity.Drone;
import com.example.dronepizza.entity.DroneStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface DroneRepository extends JpaRepository<Drone, Long> {
    Optional<Drone> findBySerienummer(UUID serienummer);
    List<Drone> findByStatus(DroneStatus status);
}