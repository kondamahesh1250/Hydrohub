package com.hydrohub.Hydrohub.repository;

import com.hydrohub.Hydrohub.entity.WaterData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WaterDataRepository extends JpaRepository<WaterData, Long> {

    List<WaterData> findByApprovedTrue();

    List<WaterData> findByApprovedFalse();
}

