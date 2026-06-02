package com.hydrohub.Hydrohub.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "water_data")
@Data
public class WaterData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String location;
    private double phLevel;
    private double turbidity;
    private String supplyStatus;

    private boolean approved = false;

    @ManyToOne
    private User createdBy;

    private LocalDateTime createdAt = LocalDateTime.now();
}
