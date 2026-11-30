package com.mohali.woodworks.controller;

import com.mohali.woodworks.model.Furniture;
import com.mohali.woodworks.service.FurnitureService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/furniture")
public class FurnitureController {
    private final FurnitureService furnitureService;
    @PostMapping
    public Furniture addFurniture(@Valid @RequestBody Furniture furniture){
        return furnitureService.addFurniture(furniture);
    }
    @GetMapping
    public List<Furniture> getAllFurniture(){
        return furnitureService.getAllFurniture();
    }
    @PutMapping("/{id}")
    public Furniture updateFurniture(@PathVariable Long id, @Valid @RequestBody Furniture furniture){
        return furnitureService.updateFurniture(id, furniture);
    }
    @DeleteMapping("/{id}")
    public void deleteFurniture(@PathVariable Long id){
        furnitureService.deleteFurniture(id);
    }
}
