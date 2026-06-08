package com.example.BuildEase.BuildEaseApp.service;

import com.example.BuildEase.BuildEaseApp.dto.FeedbackDto;
import com.example.BuildEase.BuildEaseApp.entity.enums.Category;

import java.util.List;

public interface FeedbackService {

    FeedbackDto createFeedback(FeedbackDto feedbackDto);

    FeedbackDto getFeedbackById(Long id);

    List<FeedbackDto> getAllFeedbacks();

    List<FeedbackDto> getFeedbacksByMaterialId(Long materialId);

    List<FeedbackDto> getFeedbacksByCategory(Category category);

    FeedbackDto updateFeedback(Long id, FeedbackDto feedbackDto);

    void deleteFeedbackById(Long id);
}
