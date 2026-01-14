package com.example.dronepizza.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@Table(name = "leveringer")
public class Levering {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "drone_id")
    private Drone drone;
    
    @OneToOne(optional = false)
    @JoinColumn(name = "pizza_id", nullable = false)
    private Pizza pizza;
    
    @Column(nullable = false)
    private LocalDateTime forventetLeveringstidspunkt;
    
    @Column
    private LocalDateTime faktiskLeveringstidspunkt;
}