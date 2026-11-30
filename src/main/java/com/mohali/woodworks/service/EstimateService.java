package com.mohali.woodworks.service;

import com.mohali.woodworks.exception.CustomOrderException;
import com.mohali.woodworks.exception.ResourceNotFoundException;
import com.mohali.woodworks.model.*;
import com.mohali.woodworks.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EstimateService {
    private final EstimateRepository estimateRepository;
    private final EstimateItemRepository estimateItemRepository;
    private final CustomerRepository customerRepository;
    private final FurnitureRepository furnitureRepository;
    private final WoodRepository woodRepository;
    private final PriceTierService priceTierService;
    private final ExtraChargeRepository extraChargeRepository;

    public Estimate createEstimate(Long customerId){
        Customer customer = customerRepository.findById(customerId).orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
        Estimate estimate = new Estimate();
        estimate.setCustomer(customer);
        estimate.setCreatedAt(LocalDateTime.now());
        estimate.setTotal(0.0);
        return estimateRepository.save(estimate);
    }

    public Estimate getEstimate(Long id){
        return estimateRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Estimate not found"));
    }

    public EstimateItem addItem(Long estimateId, Long furnitureId, Long woodId, Double length, Double width, Double height, String color, Integer quantity, String style){
        Estimate estimate = estimateRepository.findById(estimateId).orElseThrow(() -> new ResourceNotFoundException("Estimate not found"));
        Furniture furniture = furnitureRepository.findById(furnitureId).orElseThrow(() -> new ResourceNotFoundException("Furniture not found"));
        Wood wood = woodId == null? null : woodRepository.findById(woodId).orElseThrow(() -> new ResourceNotFoundException("Wood not found"));
        Double linePrice = priceTierService.calculateLinePrice(furniture, wood, length,width, quantity, style);
        if(linePrice == null)
            throw new CustomOrderException("Size too large!!! Custom Order Needed");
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
        estimateItem.setStyle(style);
        estimate.setTotal(linePrice + estimate.getTotal());
        estimateRepository.save(estimate);
        return estimateItemRepository.save(estimateItem);
    }

    public List<EstimateItem> getItems(Long estimateId){
        return estimateItemRepository.findByEstimateId(estimateId);
    }

    public ExtraCharge addExtraCharge(Long estimateId, ExtraCharge charge) {
        Estimate estimate = getEstimate(estimateId);
        charge.setEstimate(estimate);
        estimate.setTotal(estimate.getTotal() + charge.getAmount());
        estimateRepository.save(estimate);
        return extraChargeRepository.save(charge);
    }

    public Estimate setDiscount(Long estimateId, Double discount) {
        Estimate estimate = getEstimate(estimateId);
        estimate.setDiscount(discount);
        return estimateRepository.save(estimate);
    }
}
