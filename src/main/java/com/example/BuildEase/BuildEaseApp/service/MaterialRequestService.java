package com.example.BuildEase.BuildEaseApp.service;

import com.example.BuildEase.BuildEaseApp.dto.MaterialRequestDto;
import com.example.BuildEase.BuildEaseApp.entity.enums.Status;
import com.example.BuildEase.BuildEaseApp.entity.enums.UrgencyLevel;

import java.util.List;

public interface MaterialRequestService {

    MaterialRequestDto addMaterialRequest(MaterialRequestDto materialRequestDto);

    MaterialRequestDto getMaterialRequestById(Long id);

    List<MaterialRequestDto> getALLMaterialRequests();

    List<MaterialRequestDto> getMaterialRequestByStatus(Status status);

    List<MaterialRequestDto> getMaterialRequestByUrgencyLevel(UrgencyLevel urgencyLevel);

    List<MaterialRequestDto> getMaterialRequestByMaterialId(Long materialId);

    MaterialRequestDto updateMaterialRequestStatus(Long id, Status status);

    MaterialRequestDto updateMaterialRequest(Long id, MaterialRequestDto materialRequestDto);

    void deleteMaterialRequest(Long id);



}
