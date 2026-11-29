package com.mohali.woodworks.service;

import com.mohali.woodworks.model.*;
import com.mohali.woodworks.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class EstimateService {
    private final EstimateRepository estimateRepository;
    private final EstimateItemRepository estimateItemRepository;
    private final CustomerRepository customerRepository;
    private final FurnitureRepository furnitureRepository;
    private final WoodRepository woodRepository;
    private final PriceTierService priceTierService;

    public Estimate createEstimate(Long customerId){
        Customer customer = customerRepository.findById(customerId).orElseThrow();
        Estimate estimate = new Estimate();
        estimate.setCustomer(customer);
        estimate.setCreatedAt(LocalDateTime.now());
        estimate.setTotal(0.0);
        return estimateRepository.save(estimate);
    }
    public Estimate getEstimate(Long id){
        return estimateRepository.findById(id).orElseThrow();
    }
    public EstimateItem addItem(Long estimateId, Long furnitureId, Long woodId, Double length, Double width, Double height, String color, Integer quantity){
        Estimate estimate = estimateRepository.findById(estimateId).orElseThrow();
        Furniture furniture = furnitureRepository.findById(furnitureId).orElseThrow();
        Wood wood = woodId == null? null : woodRepository.findById(woodId).orElseThrow();
        Double linePrice = priceTierService.calculateLinePrice(furniture, wood, length,width, quantity);
        if(linePrice == null)
            throw new RuntimeException("Size too large!!! Customer Order Needed");
        EstimateItem estimateItem = new EstimateItem();
        estimateItem.setColor(color);
        estimateItem.setEstimate(estimate);
        estimateItem.setFurniture(furniture);
        estimateItem.setHeight(height);
        estimateItem.setLength(length);
        estimateItem.setWidth(width);
        estimateItem.setLinePrice(linePrice);
        estimateItem.setQuantity(quantity);
        estimateItem.setWood(wood);
        estimate.setTotal(linePrice + estimate.getTotal());
        estimateRepository.save(estimate);
        return estimateItemRepository.save(estimateItem);
    }
}
