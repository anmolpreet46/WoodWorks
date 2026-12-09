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

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
        furniture.setBaseRate(100.0);
        Double result = priceTierService.calculateLinePrice(furniture, null, 2.0, 3.0, 2, "ONE");
        assertEquals(1200.0, result);
    }

    @Test
    void calculateLinePrice_areaBothSides_usesBothSidesRate(){
        Furniture furniture = new Furniture();
        furniture.setPricingType("AREA");
        furniture.setBaseRate(100.0);
        furniture.setBothSidesRate(150.0);
        Double result = priceTierService.calculateLinePrice(furniture, null, 2.0, 3.0, 2, "BOTH");
        assertEquals(1800.0, result);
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
        small.setPrice(5000.0);
        PriceTier large = new PriceTier();
        large.setMaxLength(7.0);
        large.setMaxWidth(3.0);
        large.setPrice(9000.0);
        when(priceTierRepository.findByFurnitureIdAndWoodIdOrderByMaxLengthAscMaxWidthAsc(1L, 2L)).thenReturn(List.of(small, large));
        Double result = priceTierService.calculateLinePrice(furniture, wood, 5.0, 2.5, 2, null);
        assertEquals( 18000.0, result);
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
        small.setPrice(5000.0);
        PriceTier large = new PriceTier();
        large.setMaxLength(7.0);
        large.setMaxWidth(3.0);
        large.setPrice(9000.0);
        when(priceTierRepository.findByFurnitureIdAndWoodIdOrderByMaxLengthAscMaxWidthAsc(1L, 2L)).thenReturn(List.of(small, large));
        Double result = priceTierService.calculateLinePrice(furniture, wood, 10.0, 2.5, 2, null);
        assertEquals( null, result);
    }
}
