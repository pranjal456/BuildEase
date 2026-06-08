package com.example.BuildEase.BuildEaseApp.entity;

import com.example.BuildEase.BuildEaseApp.entity.enums.AvailabilityStatus;
import com.example.BuildEase.BuildEaseApp.entity.enums.Category;
import com.example.BuildEase.BuildEaseApp.entity.enums.UnitType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Material {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long materialId;
    private String materialName;
    private String description;

    @Enumerated(EnumType.STRING)
    private Category category;

    private Double pricePerUnit;

    @Enumerated(EnumType.STRING)
    private UnitType unitType;

    @Enumerated(EnumType.STRING)
    private AvailabilityStatus availabilityStatus;
}
