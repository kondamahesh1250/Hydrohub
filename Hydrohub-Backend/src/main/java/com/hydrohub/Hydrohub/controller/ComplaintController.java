package com.hydrohub.Hydrohub.controller;

import com.hydrohub.Hydrohub.entity.Complaint;
import com.hydrohub.Hydrohub.service.ComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin
public class ComplaintController {

    @Autowired
    private ComplaintService service;

    // USER
    @PostMapping("/submit/{userId}")
    public Complaint submit(@PathVariable Long userId,
                            @RequestBody Complaint complaint) {
        return service.submit(userId, complaint);
    }

    // ADMIN
    @GetMapping("/all")
    public List<Complaint> all() {
        return service.allComplaints();
    }

    // AUTHORITY
    @GetMapping("/location/{location}")
    public List<Complaint> byLocation(@PathVariable String location) {
        return service.byLocation(location);
    }

    @PutMapping("/{id}/status/{status}")
    public Complaint update(@PathVariable Long id,
                            @PathVariable String status) {
        return service.updateStatus(id, status);
    }
}

