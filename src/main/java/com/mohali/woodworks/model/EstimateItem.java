package com.mohali.woodworks.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EstimateItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Estimate estimate;
    @ManyToOne
    private Furniture furniture;
    @ManyToOne
    private Wood wood;
    private String color;
    private Double length;
    private Double width;
    private Double height;
    private Integer quantity;
    private BigDecimal linePrice;
    private String style;
}
