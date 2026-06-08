package com.example.BuildEase.BuildEaseApp.controller;

import com.example.BuildEase.BuildEaseApp.dto.MaterialRequestDto;
import com.example.BuildEase.BuildEaseApp.entity.enums.Status;
import com.example.BuildEase.BuildEaseApp.entity.enums.UrgencyLevel;
import com.example.BuildEase.BuildEaseApp.service.MaterialRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/materialRequest")
@RequiredArgsConstructor
public class MaterialRequestController {

    private final MaterialRequestService materialRequestService;

    @PostMapping
    public ResponseEntity<MaterialRequestDto> addMaterialRequest(@RequestBody MaterialRequestDto materialRequestDto) {
        MaterialRequestDto created = materialRequestService.addMaterialRequest(materialRequestDto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping(path = "/status/{status}")
    public ResponseEntity<List<MaterialRequestDto>> getMaterialRequestByStatus(@PathVariable Status status) {
        List<MaterialRequestDto> materialRequests = materialRequestService.getMaterialRequestByStatus(status);
        return ResponseEntity.ok(materialRequests);
    }

    @GetMapping(path = "/urgency/{urgencyLevel}")
    public ResponseEntity<List<MaterialRequestDto>> getMaterialRequestByUrgencyLevel(@PathVariable UrgencyLevel urgencyLevel) {
        List<MaterialRequestDto> materialRequests = materialRequestService.getMaterialRequestByUrgencyLevel(urgencyLevel);
        return ResponseEntity.ok(materialRequests);
    }

    @GetMapping(path = "/material/{materialId}")
    public ResponseEntity<List<MaterialRequestDto>> getMaterialRequestByMaterialId(@PathVariable Long materialId) {
        List<MaterialRequestDto> materialRequests = materialRequestService.getMaterialRequestByMaterialId(materialId);
        return ResponseEntity.ok(materialRequests);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<MaterialRequestDto> getMaterialRequestById(@PathVariable Long id) {
        MaterialRequestDto materialRequestDto = materialRequestService.getMaterialRequestById(id);
        return ResponseEntity.ok(materialRequestDto);
    }

    @GetMapping
    public ResponseEntity<List<MaterialRequestDto>> getAllMaterialRequests() {
        List<MaterialRequestDto> materialRequest = materialRequestService.getALLMaterialRequests();
        return ResponseEntity.ok(materialRequest);
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<MaterialRequestDto> updateMaterialRequest(@PathVariable Long id,  @RequestBody MaterialRequestDto materialRequestDto) {
        MaterialRequestDto updated = materialRequestService.updateMaterialRequest(id, materialRequestDto);
        return ResponseEntity.ok(updated);
    }

    @PutMapping(path = "/{id}/status")
    public ResponseEntity<MaterialRequestDto> updateMaterialRequestStatus(
            @PathVariable Long id,
            @RequestParam Status status) {
        MaterialRequestDto updated = materialRequestService.updateMaterialRequestStatus(id, status);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deleteMaterialRequest(@PathVariable Long id) {
        materialRequestService.deleteMaterialRequest(id);
        return ResponseEntity.noContent().build();
    }

}
