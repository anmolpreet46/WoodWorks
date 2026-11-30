package com.mohali.woodworks.dto;
import lombok.Data;

@Data
public class AddItemRequest {
    private Long furnitureId;
    private Long woodId;
    private Double length;
    private Double width;
    private Double height;
    private String color;
    private Integer quantity;
    private String style;
}