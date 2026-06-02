package com.hydrohub.Hydrohub.repository;

import com.hydrohub.Hydrohub.entity.Alert;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlertRepository extends JpaRepository<Alert, Long> {

    List<Alert> findAllByOrderByCreatedAtDesc();

    List<Alert> findByLocation(String location);
}

