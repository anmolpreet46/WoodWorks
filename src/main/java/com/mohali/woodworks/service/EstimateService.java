package com.mohali.woodworks.service;

import com.mohali.woodworks.dto.CartItemRequest;
import com.mohali.woodworks.dto.EstimateListRow;
import com.mohali.woodworks.dto.EstimateResponse;
import com.mohali.woodworks.dto.SaveEstimateRequest;
import com.mohali.woodworks.exception.CustomOrderException;
import com.mohali.woodworks.exception.ResourceNotFoundException;
import com.mohali.woodworks.model.*;
import com.mohali.woodworks.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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

    public EstimateResponse getEstimateSummary(Long estimateId) {
        Estimate estimate = getEstimate(estimateId);
        List<EstimateItem> items = estimateItemRepository.findByEstimateId(estimateId);
        List<ExtraCharge> charges = extraChargeRepository.findByEstimateId(estimateId);

        EstimateResponse response = new EstimateResponse();
        response.setEstimateId(estimate.getId());
        response.setCustomerName(estimate.getCustomer().getName());

        List<EstimateResponse.ItemRow> itemRows = new ArrayList<>();
        for (EstimateItem item : items) {
            EstimateResponse.ItemRow row = new EstimateResponse.ItemRow();
            row.setFurniture(item.getFurniture().getName());
            row.setWood(item.getWood() == null ? null : item.getWood().getName());
            row.setStyle(item.getStyle());
            row.setColor(item.getColor());
            row.setLength(item.getLength());
            row.setWidth(item.getWidth());
            row.setQuantity(item.getQuantity());
            row.setLinePrice(item.getLinePrice());
            itemRows.add(row);
        }

        List<EstimateResponse.ChargeRow> chargeRows = new ArrayList<>();
        for (ExtraCharge charge : charges) {
            EstimateResponse.ChargeRow row = new EstimateResponse.ChargeRow();
            row.setDescription(charge.getDescription());
            row.setAmount(charge.getAmount());
            chargeRows.add(row);
        }

        double discount = estimate.getDiscount() == null ? 0.0 : estimate.getDiscount();
        response.setItems(itemRows);
        response.setCharges(chargeRows);
        response.setTotal(estimate.getTotal());
        response.setDiscount(discount);
        response.setFinalPrice(estimate.getTotal() - discount);
        return response;
    }

    public List<EstimateListRow> getCustomerEstimate(Long customerId){
        List<Estimate> list= estimateRepository.findByCustomerId(customerId);
        List<EstimateListRow> rowList = new ArrayList<>();
        for(Estimate estimate: list){
            EstimateListRow estimateListRow = new EstimateListRow();
            estimateListRow.setCreatedAt(estimate.getCreatedAt());
            Double discount = estimate.getDiscount() == null? 0.0 : estimate.getDiscount();
            estimateListRow.setDiscount(discount);
            estimateListRow.setFinalPrice(estimate.getTotal() - discount);
            estimateListRow.setTotal(estimate.getTotal());
            estimateListRow.setId(estimate.getId());
            rowList.add(estimateListRow);
        }
        return rowList;
    }

    public Double previewPrice(CartItemRequest req) {
        Furniture furniture = furnitureRepository.findById(req.getFurnitureId())
                .orElseThrow(() -> new ResourceNotFoundException("Furniture not found"));
        Wood wood = null;
        if (req.getWoodId() != null) {
            wood = woodRepository.findById(req.getWoodId())
                    .orElseThrow(() -> new ResourceNotFoundException("Wood not found"));
        }
        Double price = priceTierService.calculateLinePrice(
                furniture, wood, req.getLength(), req.getWidth(), req.getQuantity(), req.getStyle());
        if (price == null) {
            throw new CustomOrderException("Size too large!!! Custom Order Needed");
        }
        return price;
    }

    @Transactional
    public Estimate saveEstimate(SaveEstimateRequest req) {
        Estimate estimate = createEstimate(req.getCustomerId());
        for (CartItemRequest line : mergeLines(req.getItems())) {
            addItem(estimate.getId(), line.getFurnitureId(), line.getWoodId(),
                    line.getLength(), line.getWidth(), line.getHeight(), "",
                    line.getQuantity(), line.getStyle());
        }
        return getEstimate(estimate.getId());
    }

    private List<CartItemRequest> mergeLines(List<CartItemRequest> lines) {
        Map<String, CartItemRequest> merged = new LinkedHashMap<>();
        for (CartItemRequest line : lines) {
            String key = line.getFurnitureId() + "|" + line.getWoodId() + "|" + line.getLength()
                    + "|" + line.getWidth() + "|" + line.getHeight() + "|" + line.getStyle();
            CartItemRequest existing = merged.get(key);
            if (existing == null) {
                merged.put(key, line);
            } else {
                existing.setQuantity(existing.getQuantity() + line.getQuantity());
            }
        }
        return new ArrayList<>(merged.values());
    }
}
