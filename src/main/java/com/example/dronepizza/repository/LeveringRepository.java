package com.example.dronepizza.repository;

import com.example.dronepizza.entity.Drone;
import com.example.dronepizza.entity.Levering;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface LeveringRepository extends JpaRepository<Levering, Long> {
    List<Levering> findByDrone(Drone drone);
    List<Levering> findByDroneIsNull();
    List<Levering> findByFaktiskLeveringstidspunktIsNull();
    List<Levering> findByForventetLeveringstidspunktBefore(LocalDateTime tidspunkt);
}