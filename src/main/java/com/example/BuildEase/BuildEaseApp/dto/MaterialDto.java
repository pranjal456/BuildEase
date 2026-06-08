package com.example.BuildEase.BuildEaseApp.dto;

import com.example.BuildEase.BuildEaseApp.entity.enums.AvailabilityStatus;
import com.example.BuildEase.BuildEaseApp.entity.enums.Category;
import com.example.BuildEase.BuildEaseApp.entity.enums.UnitType;
import lombok.Data;

@Data
public class MaterialDto {

    private Long materialId;
    private String materialName;
    private String description;
    private Category category;
    private Double pricePerUnit;
    private UnitType unitType;
    private AvailabilityStatus availabilityStatus;
}
