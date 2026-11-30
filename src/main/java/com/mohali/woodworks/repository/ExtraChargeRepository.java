package com.mohali.woodworks.repository;

import com.mohali.woodworks.model.ExtraCharge;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExtraChargeRepository extends JpaRepository<ExtraCharge, Long> {
    List<ExtraCharge> findByEstimateId(Long id);
}
