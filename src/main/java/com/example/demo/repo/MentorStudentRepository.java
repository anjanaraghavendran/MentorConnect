package com.example.demo.repo;

import com.example.demo.model.MentorStudent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MentorStudentRepository extends JpaRepository<MentorStudent, Integer> {
    List<MentorStudent> findByMentorId(Integer mentorId);
}