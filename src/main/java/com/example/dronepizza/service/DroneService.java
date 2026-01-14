package com.example.dronepizza.service;

import com.example.dronepizza.entity.Drone;
import com.example.dronepizza.entity.DroneStatus;
import com.example.dronepizza.repository.DroneRepository;
import com.example.dronepizza.util.EntityValidator;
import io.servgen.annotation.ServGen;
import org.springframework.stereotype.Service;

@Service
@ServGen(entity = Drone.class, repository = DroneRepository.class)
public class DroneService extends BaseDroneService{
    public DroneService(DroneRepository repository) {
        super(repository);
    }

    @Override
    public Drone findById(Long id) {
        return EntityValidator.findByIdOrThrow(repository, id);
    }

    public Drone updateStatus(Long id, DroneStatus status) {
        Drone drone = EntityValidator.findByIdOrThrow(repository, id);
        drone.setStatus(status);
        return repository.save(drone);
    }
}
