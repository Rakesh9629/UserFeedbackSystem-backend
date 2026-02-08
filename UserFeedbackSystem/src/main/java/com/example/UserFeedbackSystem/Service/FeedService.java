package com.example.UserFeedbackSystem.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.UserFeedbackSystem.Entity.FeedEntity;
import com.example.UserFeedbackSystem.Repo.FeedRepo;

@Service
public class FeedService {

    @Autowired
    private FeedRepo feedbackRepository;

    public List<FeedEntity> getAllFeedback() {
        return feedbackRepository.findAll();
    }

    public Optional<FeedEntity> getFeedbackById(int id) {
        return feedbackRepository.findById(id);
    }

    public FeedEntity saveFeedback(FeedEntity feedback) {
        return feedbackRepository.save(feedback);
    }

    public FeedEntity updateFeedback(int id, FeedEntity feedbackDetails) {
        return feedbackRepository.findById(id).map(feedback -> {
            feedback.setUsername(feedbackDetails.getUsername());
            feedback.setComment(feedbackDetails.getComment());
            feedback.setRating(feedbackDetails.getRating());
            return feedbackRepository.save(feedback);
        }).orElseThrow(() -> new RuntimeException("Feedback not found"));
    }

    public void deleteFeedback(int id) {
        feedbackRepository.deleteById(id);
    }
}
