package com.mohali.woodworks.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class EstimateResponse {
    private Long estimateId;
    private String customerName;
    private List<ItemRow> items;
    private List<ChargeRow> charges;
    private BigDecimal total;
    private BigDecimal discount;
    private BigDecimal finalPrice;

    @Data
    public static class ItemRow {
        private String furniture;
        private String wood;
        private String style;
        private String color;
        private Double length;
        private Double width;
        private Integer quantity;
        private BigDecimal linePrice;
    }

    @Data
    public static class ChargeRow {
        private String description;
        private BigDecimal amount;
    }
}