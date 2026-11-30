package com.mohali.woodworks.dto;

import lombok.Data;
import java.util.List;

@Data
public class EstimateResponse {
    private Long estimateId;
    private String customerName;
    private List<ItemRow> items;
    private List<ChargeRow> charges;
    private Double total;
    private Double discount;
    private Double finalPrice;

    @Data
    public static class ItemRow {
        private String furniture;
        private String wood;
        private String style;
        private String color;
        private Double length;
        private Double width;
        private Integer quantity;
        private Double linePrice;
    }

    @Data
    public static class ChargeRow {
        private String description;
        private Double amount;
    }
}