package com.mohali.woodworks.dto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

//remove this dto class as it is not in use now
@Data
public class AddItemRequest {
    @NotNull
    private Long furnitureId;
    private Long woodId;
    @NotNull
    @Positive
    private Double length;
    @NotNull
    @Positive
    private Double width;
    private Double height;
    private String color;
    @NotNull
    @Positive
    private Integer quantity;
    private String style;
}