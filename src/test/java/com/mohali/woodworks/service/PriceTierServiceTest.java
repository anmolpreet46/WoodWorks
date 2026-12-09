package com.mohali.woodworks.service;

import com.mohali.woodworks.model.Furniture;
import com.mohali.woodworks.model.PriceTier;
import com.mohali.woodworks.model.Wood;
import com.mohali.woodworks.repository.PriceTierRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PriceTierServiceTest {
    @Mock
    private PriceTierRepository priceTierRepository;
    @InjectMocks
    private PriceTierService priceTierService;

    @Test
    void calculateLinePrice_areaOneSide_usesBaseRate(){
        Furniture furniture = new Furniture();
        furniture.setPricingType("AREA");
        furniture.setBaseRate(BigDecimal.valueOf(100));
        BigDecimal result = priceTierService.calculateLinePrice(furniture, null, 2.0, 3.0, 2, "ONE");
        assertEquals(0,BigDecimal.valueOf(1200).compareTo(result));
    }

    @Test
    void calculateLinePrice_areaBothSides_usesBothSidesRate(){
        Furniture furniture = new Furniture();
        furniture.setPricingType("AREA");
        furniture.setBaseRate(BigDecimal.valueOf(100));
        furniture.setBothSidesRate(BigDecimal.valueOf(150));
        BigDecimal result = priceTierService.calculateLinePrice(furniture, null, 2.0, 3.0, 2, "BOTH");
        assertEquals(0,BigDecimal.valueOf(1800).compareTo(result));
    }

    @Test
    void tierPricingPicksFirstTierThatFits(){
        Furniture furniture = new Furniture();
        furniture.setId(1L);
        furniture.setPricingType("TIER");
        Wood wood = new Wood();
        wood.setId(2L);
        PriceTier small = new PriceTier();
        small.setMaxLength(3.0);
        small.setMaxWidth(2.0);
        small.setPrice(BigDecimal.valueOf(5000));
        PriceTier large = new PriceTier();
        large.setMaxLength(7.0);
        large.setMaxWidth(3.0);
        large.setPrice(BigDecimal.valueOf(9000));
        when(priceTierRepository.findByFurnitureIdAndWoodIdOrderByMaxLengthAscMaxWidthAsc(1L, 2L)).thenReturn(List.of(small, large));
        BigDecimal result = priceTierService.calculateLinePrice(furniture, wood, 5.0, 2.5, 2, null);
        assertEquals( 0,BigDecimal.valueOf(18000).compareTo(result));
    }

    @Test
    void tierPricingReturnsNullWhenNoTierFits(){
        Furniture furniture = new Furniture();
        furniture.setId(1L);
        furniture.setPricingType("TIER");
        Wood wood = new Wood();
        wood.setId(2L);
        PriceTier small = new PriceTier();
        small.setMaxLength(3.0);
        small.setMaxWidth(2.0);
        small.setPrice(BigDecimal.valueOf(5000));
        PriceTier large = new PriceTier();
        large.setMaxLength(7.0);
        large.setMaxWidth(3.0);
        large.setPrice(BigDecimal.valueOf(9000));
        when(priceTierRepository.findByFurnitureIdAndWoodIdOrderByMaxLengthAscMaxWidthAsc(1L, 2L)).thenReturn(List.of(small, large));
        BigDecimal result = priceTierService.calculateLinePrice(furniture, wood, 10.0, 2.5, 2, null);
        assertNull(result);
    }
}
