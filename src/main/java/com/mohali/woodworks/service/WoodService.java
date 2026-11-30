package com.mohali.woodworks.service;

import com.mohali.woodworks.exception.ResourceNotFoundException;
import com.mohali.woodworks.model.Wood;
import com.mohali.woodworks.repository.WoodRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WoodService {
    private final WoodRepository woodRepository;
    public Wood addWood(Wood wood){
        return woodRepository.save(wood);
    }
    public List<Wood> getAllWoods(){
        return woodRepository.findAll();
    }
    public Wood updateWood(Long id, Wood wood){
        Wood existing = woodRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Wood not found"));
        existing.setName(wood.getName());
        existing.setPrice(wood.getPrice());
        return woodRepository.save(existing);
    }
    public void deleteWood(Long id) {
        if (!woodRepository.existsById(id)) {
            throw new ResourceNotFoundException("Wood not found");
        }
        woodRepository.deleteById(id);
    }
}
