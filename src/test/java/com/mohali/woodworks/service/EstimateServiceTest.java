package com.mohali.woodworks.service;

import com.mohali.woodworks.dto.CartItemRequest;
import com.mohali.woodworks.dto.EstimateResponse;
import com.mohali.woodworks.model.Customer;
import com.mohali.woodworks.model.Estimate;
import com.mohali.woodworks.repository.EstimateItemRepository;
import com.mohali.woodworks.repository.EstimateRepository;
import com.mohali.woodworks.repository.ExtraChargeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EstimateServiceTest {
    @Mock
    private EstimateRepository estimateRepository;
    @Mock
    private EstimateItemRepository estimateItemRepository;
    @Mock
    private ExtraChargeRepository extraChargeRepository;

    @InjectMocks
    private EstimateService estimateService;

    @Test
    void mergeLinesCombinedIdenticalLines(){
        CartItemRequest item1 = new CartItemRequest();
        item1.setFurnitureId(1L);
        item1.setFurnitureId(2L);
        item1.setLength(7.0);
        item1.setWidth(3.0);
        item1.setQuantity(1);
        CartItemRequest item2 = new CartItemRequest();
        item2.setFurnitureId(1L);
        item2.setFurnitureId(2L);
        item2.setLength(7.0);
        item2.setWidth(3.0);
        item2.setQuantity(2);
        CartItemRequest item3 = new CartItemRequest();
        item3.setFurnitureId(1L);
        item3.setFurnitureId(2L);
        item3.setLength(6.0);
        item3.setWidth(3.0);
        item3.setQuantity(2);
        List<CartItemRequest> result = estimateService.mergeLines(List.of(item1, item2, item3));
        assertEquals(2, result.size());
        assertEquals(3,result.getFirst().getQuantity());
    }

    @Test
    void summaryFinalPriceIsTotalMinusDiscount(){
        Customer customer = new Customer();
        customer.setName("Shai");
        Estimate estimate = new Estimate();
        estimate.setId(1L);
        estimate.setCustomer(customer);
        estimate.setTotal(new BigDecimal("10000"));
        estimate.setDiscount(new BigDecimal("500"));
        when(estimateRepository.findById(1L)).thenReturn(Optional.of(estimate));
        EstimateResponse result = estimateService.getEstimateSummary(1L);
        assertEquals(0, new BigDecimal("9500").compareTo(result.getFinalPrice()));
    }

    @Test
    void summaryTreatsMissingDiscountAsZero(){
        Customer customer = new Customer();
        customer.setName("Shai");
        Estimate estimate = new Estimate();
        estimate.setId(1L);
        estimate.setCustomer(customer);
        estimate.setTotal(BigDecimal.valueOf(10000));
        when(estimateRepository.findById(1L)).thenReturn(Optional.of(estimate));
        EstimateResponse result = estimateService.getEstimateSummary(1L);
        assertEquals(0, BigDecimal.valueOf(10000).compareTo(result.getFinalPrice()));
    }
}
