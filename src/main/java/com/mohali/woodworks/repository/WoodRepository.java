package com.mohali.woodworks.repository;

import com.mohali.woodworks.model.Wood;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WoodRepository extends JpaRepository<Wood, Long> {
}
