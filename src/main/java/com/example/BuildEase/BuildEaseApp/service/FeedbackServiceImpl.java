package com.example.BuildEase.BuildEaseApp.service;

import com.example.BuildEase.BuildEaseApp.dto.FeedbackDto;
import com.example.BuildEase.BuildEaseApp.entity.Feedback;
import com.example.BuildEase.BuildEaseApp.entity.enums.Category;
import com.example.BuildEase.BuildEaseApp.repository.FeedbackRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FeedbackServiceImpl implements FeedbackService {

    private final FeedbackRepository feedbackRepository;
    private final ModelMapper modelMapper;

    @Override
    public FeedbackDto createFeedback(FeedbackDto feedbackDto) {
        Feedback feedback = modelMapper.map(feedbackDto, Feedback.class);
        Feedback added = feedbackRepository.save(feedback);
        return modelMapper.map(added, FeedbackDto.class);
    }

    @Override
    public FeedbackDto getFeedbackById(Long id) {
        Feedback feedback = feedbackRepository.findById(id).orElseThrow();
        return modelMapper.map(feedback, FeedbackDto.class);
    }

    @Override
    public List<FeedbackDto> getAllFeedbacks() {
        List<Feedback> feedbacks = feedbackRepository.findAll();
        return feedbacks
                .stream()
                .map(feedback -> modelMapper.map(feedback, FeedbackDto.class))
                .toList();
    }

    @Override
    public List<FeedbackDto> getFeedbacksByMaterialId(Long materialId) {
        List<Feedback> feedbacks = feedbackRepository.findByMaterialId(materialId);
        return feedbacks
                .stream()
                .map(feedback -> modelMapper.map(feedback, FeedbackDto.class))
                .toList();
    }

    @Override
    public List<FeedbackDto> getFeedbacksByCategory(Category category) {
        List<Feedback> feedbacks = feedbackRepository.findByCategory(category);
        return feedbacks
                .stream()
                .map(feedback -> modelMapper.map(feedback, FeedbackDto.class))
                .toList();
    }

    @Override
    public FeedbackDto updateFeedback(Long id, FeedbackDto feedbackDto) {
        Feedback feedback = feedbackRepository.findById(id).orElseThrow();
        modelMapper.map(feedbackDto, feedback);
        feedback.setId(id);
        Feedback updated = feedbackRepository.save(feedback);
        return modelMapper.map(updated, FeedbackDto.class);
    }

    @Override
    public void deleteFeedbackById(Long id) {
        Feedback feedback = feedbackRepository.findById(id).orElseThrow();
        feedbackRepository.deleteById(id);
    }
}
