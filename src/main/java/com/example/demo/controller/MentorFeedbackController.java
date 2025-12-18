package com.example.demo.controller;

import com.example.demo.model.MentorFeedback;
import com.example.demo.repo.MentorFeedbackRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class MentorFeedbackController {

    private final MentorFeedbackRepository feedbackRepository;

    public MentorFeedbackController(MentorFeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    // STUDENT → submit feedback
    @PostMapping("/student/feedback")
    public MentorFeedback submitFeedback(@RequestBody MentorFeedback feedback) {
        feedback.createdAt = LocalDateTime.now();
        return feedbackRepository.save(feedback);
    }

    // ADMIN → view all feedback
    @GetMapping("/admin/feedback")
    public List<MentorFeedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }

    // MENTOR → view feedback given to them
    @GetMapping("/mentor/{mentorId}/feedback")
    public List<MentorFeedback> getFeedbackForMentor(@PathVariable Integer mentorId) {
        return feedbackRepository.findByMentorId(mentorId);
    }
}