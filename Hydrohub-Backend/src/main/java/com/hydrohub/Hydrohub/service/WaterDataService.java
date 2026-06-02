package com.hydrohub.Hydrohub.service;

import com.hydrohub.Hydrohub.entity.User;
import com.hydrohub.Hydrohub.entity.WaterData;
import com.hydrohub.Hydrohub.repository.UserRepository;
import com.hydrohub.Hydrohub.repository.WaterDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WaterDataService {

    @Autowired
    private WaterDataRepository repo;

    @Autowired
    private UserRepository userRepo;

    // Authority uploads data
    public WaterData addWaterData(Long authorityId, WaterData data) {
        User authority = userRepo.findById(authorityId)
                .orElseThrow(() -> new RuntimeException("Authority not found"));

        data.setCreatedBy(authority);
        data.setApproved(false);

        return repo.save(data);
    }

    // User sees approved data
    public List<WaterData> getApprovedData() {
        return repo.findByApprovedTrue();
    }

    // Admin sees pending data
    public List<WaterData> getPendingData() {
        return repo.findByApprovedFalse();
    }

    // Admin approves data
    public WaterData approveData(Long id) {
        WaterData data = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Data not found"));

        data.setApproved(true);
        return repo.save(data);
    }
}

