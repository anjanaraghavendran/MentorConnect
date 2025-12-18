package com.example.demo.repo;

import com.example.demo.model.Performance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PerformanceRepository extends JpaRepository<Performance, Integer> {

    List<Performance> findByStudentId(Integer studentId);

    Performance findByStudentIdAndSemester(Integer studentId, Integer semester);
}