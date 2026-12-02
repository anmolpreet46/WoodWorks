package com.mohali.woodworks.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.List;

@Data
public class SaveEstimateRequest {
    @NotNull
    private Long customerId;
    @NotEmpty
    @Valid
    private List<CartItemRequest> items;
}