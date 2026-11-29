package com.mohali.woodworks.service;

import com.mohali.woodworks.model.Customer;
import com.mohali.woodworks.model.Estimate;
import com.mohali.woodworks.repository.CustomerRepository;
import com.mohali.woodworks.repository.EstimateItemRepository;
import com.mohali.woodworks.repository.EstimateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class EstimateService {
    private final EstimateRepository estimateRepository;
    private final EstimateItemRepository estimateItemRepository;
    private final CustomerRepository customerRepository;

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
}
