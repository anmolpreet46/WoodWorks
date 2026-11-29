package com.mohali.woodworks.repository;

import com.mohali.woodworks.model.Furniture;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FurnitureRepository extends JpaRepository<Furniture, Long> {
}
