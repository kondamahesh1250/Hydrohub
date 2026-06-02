package com.hydrohub.Hydrohub.controller;

import com.hydrohub.Hydrohub.entity.Alert;
import com.hydrohub.Hydrohub.service.AlertService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
@CrossOrigin
public class AlertController {

    @Autowired
    private AlertService service;

    // ADMIN / AUTHORITY
    @PostMapping("/create/{userId}")
    public Alert create(@PathVariable Long userId,
                        @RequestBody Alert alert) {
        return service.create(userId, alert);
    }

    // USER
    @GetMapping("/all")
    public List<Alert> all() {
        return service.allAlerts();
    }

    @GetMapping("/location/{location}")
    public List<Alert> location(@PathVariable String location) {
        return service.byLocation(location);
    }
}

