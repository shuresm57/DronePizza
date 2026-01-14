package com.example.dronepizza.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@Table(name = "drones")
public class Drone {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private UUID serienummer;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DroneStatus status;
    
    @ManyToOne(optional = false)
    @JoinColumn(name = "station_id", nullable = false)
    private Station station;
    
    @OneToMany(mappedBy = "drone", cascade = CascadeType.ALL)
    private List<Levering> leveringer;
}