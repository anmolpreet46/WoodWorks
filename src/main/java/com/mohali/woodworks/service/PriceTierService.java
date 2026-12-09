package com.mohali.woodworks.service;

import com.mohali.woodworks.model.Furniture;
import com.mohali.woodworks.model.PriceTier;
import com.mohali.woodworks.model.Wood;
import com.mohali.woodworks.repository.PriceTierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PriceTierService {
    private final PriceTierRepository priceTierRepository;
    public BigDecimal calculateLinePrice(Furniture furniture, Wood wood, Double length, Double width, Integer quantity, String style) {
        if ("AREA".equals(furniture.getPricingType())) {
            if ("BOTH".equalsIgnoreCase(style)) {
                return furniture.getBothSidesRate().multiply(BigDecimal.valueOf(length)).multiply(BigDecimal.valueOf(width)).multiply(BigDecimal.valueOf(quantity)).setScale(2, RoundingMode.HALF_UP);
            }
            return furniture.getBaseRate().multiply(BigDecimal.valueOf(length)).multiply(BigDecimal.valueOf(width)).multiply(BigDecimal.valueOf(quantity)).setScale(2, RoundingMode.HALF_UP);
        }
        Long woodId = wood == null ? null : wood.getId();
        List<PriceTier> tiers = priceTierRepository.findByFurnitureIdAndWoodIdOrderByMaxLengthAscMaxWidthAsc(furniture.getId(), woodId);
        for (PriceTier tier : tiers) {
            if (length <= tier.getMaxLength() && width <= tier.getMaxWidth()) {
                return tier.getPrice().multiply(BigDecimal.valueOf(quantity)).setScale(2, RoundingMode.HALF_UP);
            }
        }
        return null;
    }
    public PriceTier addPriceTier(PriceTier priceTier){
        return priceTierRepository.save(priceTier);
    }
    public List<PriceTier> getPriceTiers(){
        return priceTierRepository.findAll();
    }
}
