package com.hydrohub.Hydrohub.service;

import com.hydrohub.Hydrohub.entity.Complaint;
import com.hydrohub.Hydrohub.entity.User;
import com.hydrohub.Hydrohub.repository.ComplaintRepository;
import com.hydrohub.Hydrohub.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository repo;

    @Autowired
    private UserRepository userRepo;

    public Complaint submit(Long userId, Complaint complaint) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        complaint.setUser(user);
        complaint.setStatus("OPEN");

        return repo.save(complaint);
    }

    public List<Complaint> allComplaints() {
        return repo.findAll();
    }

    public List<Complaint> byLocation(String location) {
        return repo.findByLocation(location);
    }

    public Complaint updateStatus(Long id, String status) {
        Complaint complaint = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Complaint not found"));

        complaint.setStatus(status);
        return repo.save(complaint);
    }
}

