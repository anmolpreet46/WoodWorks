package com.mohali.woodworks.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class EstimateListRow {
    private Long id;
    private LocalDateTime createdAt;
    private BigDecimal total;
    private BigDecimal discount;
    private BigDecimal finalPrice;
}