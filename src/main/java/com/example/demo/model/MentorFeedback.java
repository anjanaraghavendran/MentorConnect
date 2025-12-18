package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "mentor_feedback")
public class MentorFeedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer feedbackId;

    @Column(name = "mentor_id", nullable = false)
    public Integer mentorId;

    @Column(name = "student_id", nullable = false)
    public Integer studentId;

    @Column(name = "feedback", nullable = false)
    public String feedback;

    @Column(name = "created_at")
    public LocalDateTime createdAt;
}