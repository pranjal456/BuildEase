package com.example.BuildEase.BuildEaseApp.service;

import com.example.BuildEase.BuildEaseApp.dto.MaterialDto;
import com.example.BuildEase.BuildEaseApp.entity.Material;
import com.example.BuildEase.BuildEaseApp.entity.enums.AvailabilityStatus;
import com.example.BuildEase.BuildEaseApp.entity.enums.Category;
import com.example.BuildEase.BuildEaseApp.repository.MaterialRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class MaterialServiceImpl implements MaterialService {

    private final MaterialRepository materialRepository;
    private final ModelMapper modelMapper;

    @Override
    public MaterialDto addMaterial(MaterialDto materialDto) {
        log.info("Adding a new Material with name {}", materialDto.getMaterialName());
        Material material = modelMapper.map(materialDto, Material.class);
        Material added = materialRepository.save(material);
        log.info("Added a new Material with id: {}", materialDto.getMaterialId());
        return modelMapper.map(added, MaterialDto.class);
    }

    @Override
    public MaterialDto getMaterialById(Long materialId) {
        log.info("Getting a material with id: {}", materialId);
        Material material = materialRepository.findById(materialId).orElseThrow();
        return modelMapper.map(material, MaterialDto.class);
    }

    @Override
    public List<MaterialDto> getAllMaterials() {
        List<Material> materials = materialRepository.findAll();
        return materials.stream()
                .map(material -> modelMapper.map(material, MaterialDto.class))
                .toList();
    }

    @Override
    public List<MaterialDto> getAvailableMaterials() {
        List<Material> materials = materialRepository.findByAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        return materials.stream()
                .map(material -> modelMapper.map(material, MaterialDto.class))
                .toList();
    }

    @Override
    public List<MaterialDto> searchMaterialsByName(String materialName) {
        List<Material> materials = materialRepository.findByMaterialNameContainingIgnoreCase(materialName);
        return materials.stream()
                .map(material -> modelMapper.map(material, MaterialDto.class))
                .toList();
    }

    @Override
    public List<MaterialDto> getMaterialsByCategory(Category category) {
        List<Material> materials = materialRepository.findByCategory(category);
        return materials.stream()
                .map(material -> modelMapper.map(material, MaterialDto.class))
                .toList();
    }

    @Override
    public MaterialDto updateAvailabilityStatus(Long materialId, AvailabilityStatus availabilityStatus) {
        Material material = materialRepository.findById(materialId).orElseThrow();
        material.setAvailabilityStatus(availabilityStatus);
        Material updatedMaterial = materialRepository.save(material);
        return modelMapper.map(updatedMaterial, MaterialDto.class);
    }

    @Override
    public MaterialDto updateMaterialById(Long materialId, MaterialDto materialDto) {
        Material material = materialRepository.findById(materialId).orElseThrow();
        modelMapper.map(materialDto, material);
        material.setMaterialId(materialId);
        material = materialRepository.save(material);
        return modelMapper.map(material, MaterialDto.class);
    }

    @Override
    public void deleteMaterialById(Long materialId) {
        Material material = materialRepository.findById(materialId).orElseThrow();
        materialRepository.deleteById(materialId);
    }
}
