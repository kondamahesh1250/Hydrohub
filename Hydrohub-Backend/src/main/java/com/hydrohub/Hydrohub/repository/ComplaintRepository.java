package com.hydrohub.Hydrohub.repository;

import com.hydrohub.Hydrohub.entity.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

    List<Complaint> findByLocation(String location);
}

