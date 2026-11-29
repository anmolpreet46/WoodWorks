package com.mohali.woodworks.service;

import com.mohali.woodworks.model.Furniture;
import com.mohali.woodworks.model.PriceTier;
import com.mohali.woodworks.model.Wood;
import com.mohali.woodworks.repository.PriceTierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PriceTierService {
    private final PriceTierRepository priceTierRepository;
    public Double calculateLinePrice(Furniture furniture, Wood wood, Double length, Double width, Integer quantity) {
        if ("AREA".equals(furniture.getPricingType())) {
            return furniture.getBaseRate() * length * width * quantity;
        }
        Long woodId = wood == null ? null : wood.getId();
        List<PriceTier> tiers = priceTierRepository.findByFurnitureIdAndWoodId(furniture.getId(), woodId);
        for (PriceTier tier : tiers) {
            if (length <= tier.getMaxLength() && width <= tier.getMaxWidth()) {
                return tier.getPrice() * quantity;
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
