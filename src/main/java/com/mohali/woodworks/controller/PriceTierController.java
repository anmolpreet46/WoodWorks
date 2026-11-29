package com.mohali.woodworks.controller;

import com.mohali.woodworks.model.PriceTier;
import com.mohali.woodworks.service.PriceTierService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pricetier")
@RequiredArgsConstructor
public class PriceTierController {
    private final PriceTierService priceTierService;
    @PostMapping
    public PriceTier addPriceTier(@RequestBody PriceTier priceTier){
        return priceTierService.addPriceTier(priceTier);
    }
    @GetMapping
    public List<PriceTier> getPriceTiers(){
        return priceTierService.getPriceTiers();
    }
}
