package com.mohali.woodworks.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class EstimateListRow {
    private Long id;
    private LocalDateTime createdAt;
    private Double total;
    private Double discount;
    private Double finalPrice;
}