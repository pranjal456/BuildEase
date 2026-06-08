package com.example.BuildEase.BuildEaseApp.controller;

import com.example.BuildEase.BuildEaseApp.dto.FeedbackDto;
import com.example.BuildEase.BuildEaseApp.entity.enums.Category;
import com.example.BuildEase.BuildEaseApp.service.FeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/feedback")
@RequiredArgsConstructor
public class FeedbackController {

    private final FeedbackService feedbackService;

    @PostMapping
    public ResponseEntity<FeedbackDto> createFeedback(@RequestBody FeedbackDto feedbackDto) {
        FeedbackDto feedback = feedbackService.createFeedback(feedbackDto);
        return new ResponseEntity<>(feedback, HttpStatus.CREATED);
    }

    @GetMapping(path = "/material/{materialId}")
    public ResponseEntity<List<FeedbackDto>> getFeedbacksByMaterialId(@PathVariable Long materialId) {
        List<FeedbackDto> feedbacks = feedbackService.getFeedbacksByMaterialId(materialId);
        return ResponseEntity.ok(feedbacks);
    }

    @GetMapping(path = "/category/{category}")
    public ResponseEntity<List<FeedbackDto>> getFeedbacksByCategory(@PathVariable Category category) {
        List<FeedbackDto> feedbacks = feedbackService.getFeedbacksByCategory(category);
        return ResponseEntity.ok(feedbacks);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<FeedbackDto> getFeedbackById(@PathVariable Long id) {
        FeedbackDto feedback = feedbackService.getFeedbackById(id);
        return ResponseEntity.ok(feedback);
    }

    @GetMapping
    public ResponseEntity<List<FeedbackDto>> getAllFeedbacks() {
        List<FeedbackDto> feedbacks = feedbackService.getAllFeedbacks();
        return ResponseEntity.ok(feedbacks);
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<FeedbackDto> updateFeedback(@PathVariable Long id, @RequestBody FeedbackDto feedbackDto) {
        FeedbackDto feedback = feedbackService.updateFeedback(id, feedbackDto);
        return ResponseEntity.ok(feedback);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deleteFeedbackById(@PathVariable Long id) {
        feedbackService.deleteFeedbackById(id);
        return ResponseEntity.noContent().build();
    }

}
