package com.example.demo.repo;

import com.example.demo.model.MentorFeedback;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MentorFeedbackRepository extends JpaRepository<MentorFeedback, Integer> {

    List<MentorFeedback> findByMentorId(Integer mentorId);

    List<MentorFeedback> findByStudentId(Integer studentId);
}