package com.hydrohub.Hydrohub.controller;

import com.hydrohub.Hydrohub.entity.WaterData;
import com.hydrohub.Hydrohub.service.WaterDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/water")
@CrossOrigin
public class WaterDataController {

    @Autowired
    private WaterDataService service;

    // AUTHORITY
    @PostMapping("/add/{authorityId}")
    public WaterData add(@PathVariable Long authorityId,
                         @RequestBody WaterData data) {
        return service.addWaterData(authorityId, data);
    }

    // USER
    @GetMapping("/approved")
    public List<WaterData> approved() {
        return service.getApprovedData();
    }

    // ADMIN
    @GetMapping("/pending")
    public List<WaterData> pending() {
        return service.getPendingData();
    }

    @PutMapping("/approve/{id}")
    public WaterData approve(@PathVariable Long id) {
        return service.approveData(id);
    }
}

