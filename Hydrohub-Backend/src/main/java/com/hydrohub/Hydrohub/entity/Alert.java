package com.hydrohub.Hydrohub.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "alerts")
@Data
public class Alert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 500)
    private String message;

    private String location;

    @ManyToOne
    private User createdBy;

    private LocalDateTime createdAt = LocalDateTime.now();
}

