package com.hydrohub.Hydrohub.service;

import com.hydrohub.Hydrohub.entity.Alert;
import com.hydrohub.Hydrohub.entity.User;
import com.hydrohub.Hydrohub.repository.AlertRepository;
import com.hydrohub.Hydrohub.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlertService {

    @Autowired
    private AlertRepository repo;

    @Autowired
    private UserRepository userRepo;

    public Alert create(Long userId, Alert alert) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        alert.setCreatedBy(user);
        return repo.save(alert);
    }

    public List<Alert> allAlerts() {
        return repo.findAllByOrderByCreatedAtDesc();
    }

    public List<Alert> byLocation(String location) {
        return repo.findByLocation(location);
    }
}
