package com.mohali.woodworks.controller;

import com.mohali.woodworks.model.Wood;
import com.mohali.woodworks.service.WoodService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/woods")
@RequiredArgsConstructor
public class WoodController {
    private final WoodService woodService;
    @PostMapping
    public Wood addWood(@Valid @RequestBody Wood wood){
        return woodService.addWood(wood);
    }
    @GetMapping
    public List<Wood> getAllWoods(){
        return woodService.getAllWoods();
    }
    @PutMapping("/{id}")
    public Wood updateWood(@PathVariable Long id, @Valid @RequestBody Wood wood) {
        return woodService.updateWood(id, wood);
    }
    @DeleteMapping("/{id}")
    public void deleteWood(@PathVariable Long id){
        woodService.deleteWood(id);
    }
}
