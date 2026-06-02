package com.hydrohub.Hydrohub.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "complaints")
@Data
public class Complaint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String location;

    @Column(length = 500)
    private String description;

    private String status; // OPEN, IN_PROGRESS, RESOLVED

    @ManyToOne
    private User user;

    private LocalDateTime createdAt = LocalDateTime.now();
}

