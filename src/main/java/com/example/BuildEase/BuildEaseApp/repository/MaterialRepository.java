package com.example.BuildEase.BuildEaseApp.repository;

import com.example.BuildEase.BuildEaseApp.entity.Material;
import com.example.BuildEase.BuildEaseApp.entity.enums.AvailabilityStatus;
import com.example.BuildEase.BuildEaseApp.entity.enums.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MaterialRepository extends JpaRepository<Material, Long> {

    List<Material> findByAvailabilityStatus(AvailabilityStatus availabilityStatus);

    List<Material> findByMaterialNameContainingIgnoreCase(String materialName);

    List<Material> findByCategory(Category category);
}
