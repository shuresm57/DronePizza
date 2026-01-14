package com.example.dronepizza.controller;

import com.example.dronepizza.entity.Drone;
import com.example.dronepizza.entity.DroneStatus;
import com.example.dronepizza.service.DroneService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
public class DroneController {
    private static final Logger log = LoggerFactory.getLogger(DroneController.class);
    private final DroneService droneService;

    public DroneController(DroneService droneService) {
        this.droneService = droneService;
    }

    @GetMapping("/droner")
    public ResponseEntity<List<Drone>> hentDroner(){
        return ResponseEntity.ok(droneService.findAll());
    }

    @PostMapping("droner/add")
    public ResponseEntity<Drone> createDrone (@RequestBody Drone drone){
        Drone savedDrone = droneService.save(drone);
        return ResponseEntity.ok(savedDrone);
    }

    @PostMapping("droner/enable/{id}")
    public ResponseEntity<Drone> enableDrone (@PathVariable Long id){
        Drone updatedDrone = droneService.updateStatus(id, DroneStatus.I_DRIFT);
        return ResponseEntity.ok(updatedDrone);
    }

    @PostMapping("droner/disable/{id}")
    public ResponseEntity<Drone> disableDrone (@PathVariable Long id){
        Drone updatedDrone = droneService.updateStatus(id,DroneStatus.UDE_AF_DRIFT);
        return ResponseEntity.ok(updatedDrone);
    }

    @PostMapping("droner/retire/{id}")
    public ResponseEntity<Drone> retireDrone (@PathVariable Long id){
        Drone updatedDrone = droneService.updateStatus(id,DroneStatus.UDFASET);
        return ResponseEntity.ok(updatedDrone);
    }
}
