package com.example.BuildEase.BuildEaseApp.repository;

import com.example.BuildEase.BuildEaseApp.entity.MaterialRequest;
import com.example.BuildEase.BuildEaseApp.entity.enums.Status;
import com.example.BuildEase.BuildEaseApp.entity.enums.UrgencyLevel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MaterialRequestRepository extends JpaRepository<MaterialRequest, Long> {

    List<MaterialRequest> findByStatus(Status status);

    List<MaterialRequest> findByUrgencyLevel(UrgencyLevel urgencyLevel);

    List<MaterialRequest> findByMaterialMaterialId(Long materialId);
}
