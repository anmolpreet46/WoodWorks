package com.mohali.woodworks.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CartItemRequest {
    @NotNull
    private Long furnitureId;
    private Long woodId;
    @NotNull @Positive
    private Double length;
    @NotNull @Positive
    private Double width;
    private Double height;
    @NotNull @Positive
    private Integer quantity;
    private String style;
}