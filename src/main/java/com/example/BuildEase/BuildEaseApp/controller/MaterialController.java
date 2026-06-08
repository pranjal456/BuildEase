package com.example.BuildEase.BuildEaseApp.controller;

import com.example.BuildEase.BuildEaseApp.dto.MaterialDto;
import com.example.BuildEase.BuildEaseApp.entity.enums.AvailabilityStatus;
import com.example.BuildEase.BuildEaseApp.entity.enums.Category;
import com.example.BuildEase.BuildEaseApp.service.MaterialService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/material")
@RequiredArgsConstructor
public class MaterialController {

    private final MaterialService materialService;

    @PostMapping
    public ResponseEntity<MaterialDto> addMaterial(@RequestBody MaterialDto materialDto) {
        MaterialDto material = materialService.addMaterial(materialDto);
        return new ResponseEntity<>(material, HttpStatus.CREATED);
    }

    @GetMapping("/search")
    public ResponseEntity<List<MaterialDto>> searchMaterialsByName(@RequestParam String materialName) {
        List<MaterialDto> materialDto = materialService.searchMaterialsByName(materialName);
        return ResponseEntity.ok(materialDto);
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<MaterialDto>> getMaterialsByCategory(@PathVariable Category category) {
        List<MaterialDto> materialDto = materialService.getMaterialsByCategory(category);
        return ResponseEntity.ok(materialDto);
    }

    @GetMapping("/{materialId}")
    public ResponseEntity<MaterialDto> getMaterial(@PathVariable Long materialId) {
        MaterialDto materialDto = materialService.getMaterialById(materialId);
        return ResponseEntity.ok(materialDto);
    }

    @GetMapping
    public ResponseEntity<List<MaterialDto>> getAllMaterials() {
        List<MaterialDto> materialDto = materialService.getAllMaterials();
        return ResponseEntity.ok(materialDto);
    }

    @GetMapping("/available")
    public ResponseEntity<List<MaterialDto>> getAvailableMaterials() {
        List<MaterialDto> materialDto = materialService.getAvailableMaterials();
        return ResponseEntity.ok(materialDto);
    }

    @PatchMapping("/{materialId}/availability-status")
    public ResponseEntity<MaterialDto> updateAvailabilityStatus(
            @PathVariable Long materialId,
            @RequestParam AvailabilityStatus availabilityStatus) {
        MaterialDto material = materialService.updateAvailabilityStatus(materialId, availabilityStatus);
        return ResponseEntity.ok(material);
    }

    @PutMapping("/{materialId}")
    public ResponseEntity<MaterialDto> updateMaterial(@PathVariable Long materialId, @RequestBody MaterialDto materialDto) {
        MaterialDto material = materialService.updateMaterialById(materialId, materialDto);
        return ResponseEntity.ok(material);
    }

    @DeleteMapping("/{materialId}")
    public ResponseEntity<Void> deleteMaterialById(@PathVariable Long materialId) {
        materialService.deleteMaterialById(materialId);
        return ResponseEntity.noContent().build();
    }

}
