package com.example.BuildEase.BuildEaseApp.service;

import com.example.BuildEase.BuildEaseApp.dto.MaterialDto;
import com.example.BuildEase.BuildEaseApp.entity.enums.AvailabilityStatus;
import com.example.BuildEase.BuildEaseApp.entity.enums.Category;

import java.util.List;

public interface MaterialService {

    MaterialDto addMaterial(MaterialDto materialDto);

    MaterialDto getMaterialById(Long materialId);

    List<MaterialDto> getAllMaterials();

    List<MaterialDto> getAvailableMaterials();

    List<MaterialDto> searchMaterialsByName(String materialName);

    List<MaterialDto> getMaterialsByCategory(Category category);

    MaterialDto updateAvailabilityStatus(Long materialId, AvailabilityStatus availabilityStatus);

    MaterialDto updateMaterialById(Long materialId, MaterialDto materialDto);

    void deleteMaterialById(Long materialId);
}
