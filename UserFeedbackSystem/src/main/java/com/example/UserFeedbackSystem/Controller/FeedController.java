package com.example.UserFeedbackSystem.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.UserFeedbackSystem.Entity.FeedEntity;
import com.example.UserFeedbackSystem.Service.FeedService;

@RestController
public class FeedController {

    @Autowired
    private FeedService feedbackService;

    @GetMapping("/getallfeedback")
    public List<FeedEntity> getAllFeedbacks() {
        return feedbackService.getAllFeedback();
    }

    @GetMapping("/getfeedback/{id}")
    public Optional<FeedEntity> getFeedbackById(@PathVariable int id) {
        return feedbackService.getFeedbackById(id);
    }

    @PostMapping("/newfeedback")
    public FeedEntity createFeedback(@RequestBody FeedEntity feedback) {
        return feedbackService.saveFeedback(feedback);
    }

    @PutMapping("/updatefeedback/{id}")
    public FeedEntity updateFeedback(@PathVariable int id, @RequestBody FeedEntity feedbackDetails) {
        return feedbackService.updateFeedback(id, feedbackDetails);
    }

    @DeleteMapping("/deletefeedback/{id}")
    public String deleteFeedback(@PathVariable int id) {
        feedbackService.deleteFeedback(id);
        return "Feedback deleted successfully!";
    }
}
