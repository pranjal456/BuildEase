package com.example.BuildEase.BuildEaseApp.dto;

import com.example.BuildEase.BuildEaseApp.entity.enums.Category;
import lombok.Data;

@Data
public class FeedbackDto {
    private Long id;
    private String feedbackText;
    private Category category;
}
