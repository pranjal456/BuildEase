package com.example.BuildEase.BuildEaseApp.dto;

import com.example.BuildEase.BuildEaseApp.entity.enums.Status;
import com.example.BuildEase.BuildEaseApp.entity.enums.UrgencyLevel;
import lombok.Data;

import java.time.LocalDate;

@Data
public class MaterialRequestDto {

    private Long id;
    private Double quantity;
    private UrgencyLevel urgencyLevel;
    private String timeSlot;
    private Status status;
    private String deliveryAddress;
    private String contactNumber;
    private String comments;
}