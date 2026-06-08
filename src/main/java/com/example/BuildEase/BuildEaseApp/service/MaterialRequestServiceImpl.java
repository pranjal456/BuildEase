package com.example.BuildEase.BuildEaseApp.service;

import com.example.BuildEase.BuildEaseApp.dto.MaterialRequestDto;
import com.example.BuildEase.BuildEaseApp.entity.MaterialRequest;
import com.example.BuildEase.BuildEaseApp.entity.enums.Status;
import com.example.BuildEase.BuildEaseApp.entity.enums.UrgencyLevel;
import com.example.BuildEase.BuildEaseApp.repository.MaterialRequestRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class MaterialRequestServiceImpl implements MaterialRequestService {

    private final MaterialRequestRepository materialRequestRepository;
    private final ModelMapper modelMapper;

    @Override
    public MaterialRequestDto addMaterialRequest(MaterialRequestDto materialRequestDto) {
        MaterialRequest materialRequest =  modelMapper.map(materialRequestDto, MaterialRequest.class);
        MaterialRequest requestAdded = materialRequestRepository.save(materialRequest);
        return modelMapper.map(requestAdded, MaterialRequestDto.class);
    }

    @Override
    public MaterialRequestDto getMaterialRequestById(Long id) {
        MaterialRequest materialRequest = materialRequestRepository.findById(id).orElseThrow();
        return modelMapper.map(materialRequest, MaterialRequestDto.class);
    }

    @Override
    public List<MaterialRequestDto> getALLMaterialRequests() {
        List<MaterialRequest> materialRequests = materialRequestRepository.findAll();
        return materialRequests
                .stream()
                .map(materialRequest -> modelMapper.map(materialRequest, MaterialRequestDto.class))
                .toList();
    }

    @Override
    public List<MaterialRequestDto> getMaterialRequestByStatus(Status status) {
        List<MaterialRequest> materialRequests = materialRequestRepository.findByStatus(status);
        return materialRequests
                .stream()
                .map(materialRequest -> modelMapper.map(materialRequest, MaterialRequestDto.class))
                .toList();
    }

    @Override
    public List<MaterialRequestDto> getMaterialRequestByUrgencyLevel(UrgencyLevel urgencyLevel) {
        List<MaterialRequest> materialRequests = materialRequestRepository.findByUrgencyLevel(urgencyLevel);
        return materialRequests
                .stream()
                .map(materialRequest -> modelMapper.map(materialRequest, MaterialRequestDto.class))
                .toList();
    }

    @Override
    public List<MaterialRequestDto> getMaterialRequestByMaterialId(Long materialId) {
        List<MaterialRequest> materialRequests = materialRequestRepository.findByMaterialMaterialId(materialId);
        return materialRequests
                .stream()
                .map(materialRequest -> modelMapper.map(materialRequest, MaterialRequestDto.class))
                .toList();
    }

    @Override
    public MaterialRequestDto updateMaterialRequestStatus(Long id, Status status) {
        MaterialRequest materialRequest = materialRequestRepository.findById(id).orElseThrow();
        materialRequest.setStatus(status);
        MaterialRequest updated = materialRequestRepository.save(materialRequest);
        return modelMapper.map(updated, MaterialRequestDto.class);
    }

    @Override
    public MaterialRequestDto updateMaterialRequest(Long id, MaterialRequestDto materialRequestDto) {
        MaterialRequest materialRequest = materialRequestRepository.findById(id).orElseThrow();
        modelMapper.map(materialRequestDto, materialRequest);
        materialRequest.setId(id);
        materialRequestRepository.save(materialRequest);
        return modelMapper.map(materialRequest, MaterialRequestDto.class);
    }

    @Override
    public void deleteMaterialRequest(Long id) {
        MaterialRequest materialRequest = materialRequestRepository.findById(id).orElseThrow();
        materialRequestRepository.delete(materialRequest);
    }
}
