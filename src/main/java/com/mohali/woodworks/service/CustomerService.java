package com.mohali.woodworks.service;

import com.mohali.woodworks.model.Customer;
import com.mohali.woodworks.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;
    public Customer findOrCreate(Customer customer){
        Optional<Customer> existingCustomer = customerRepository.findByPhoneNumber(customer.getPhoneNumber());
        if(existingCustomer.isPresent())
                return existingCustomer.get();
        return customerRepository.save(customer);
        //return existingCustomer.orElseGet(() -> customerRepository.save(customer));
    }
}
