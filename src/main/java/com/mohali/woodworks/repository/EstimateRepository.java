package com.mohali.woodworks.repository;

import com.mohali.woodworks.model.Customer;
import com.mohali.woodworks.model.Estimate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EstimateRepository extends JpaRepository<Estimate, Long> {
    List<Estimate> findByCustomerId(Long id);
}
