package com.example.dronepizza.util;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public class EntityValidator {

    public static <T> T findByIdOrThrow(JpaRepository<T, Long> repository, Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Entity med id " + id + " findes ikke");
        }
        return repository.findById(id).get();
    }
}