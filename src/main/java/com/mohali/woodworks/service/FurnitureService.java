package com.mohali.woodworks.service;

import com.mohali.woodworks.exception.ResourceNotFoundException;
import com.mohali.woodworks.model.Furniture;
import com.mohali.woodworks.repository.FurnitureRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FurnitureService {
    private final FurnitureRepository furnitureRepository;
    public Furniture addFurniture(Furniture furniture){
        return furnitureRepository.save(furniture);
    }
    public List<Furniture> getAllFurniture(){
        return furnitureRepository.findAll();
    }
    public Furniture updateFurniture(Long id, Furniture furniture){
        Furniture existing = furnitureRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Furniture not found"));
        existing.setName(furniture.getName());
        existing.setCategory(furniture.getCategory());
        existing.setPricingType(furniture.getPricingType());
        existing.setBaseRate(furniture.getBaseRate());
        existing.setBothSidesRate(furniture.getBothSidesRate());
        return furnitureRepository.save(existing);
    }
    public void deleteFurniture(Long id){
        if(!furnitureRepository.existsById(id)){
            throw new ResourceNotFoundException("Furniture not found");
        }
        furnitureRepository.deleteById(id);
    }
}
