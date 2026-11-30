package com.mohali.woodworks.repository;

import com.mohali.woodworks.model.PriceTier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PriceTierRepository extends JpaRepository<PriceTier, Long> {
    List<PriceTier> findByFurnitureIdAndWoodIdOrderByMaxLengthAscMaxWidthAsc(Long furnitureId, Long woodId);
}
