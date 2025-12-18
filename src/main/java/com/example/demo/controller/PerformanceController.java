package com.example.demo.controller;

import com.example.demo.model.Performance;
import com.example.demo.repo.PerformanceRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/performance")
public class PerformanceController {

    private final PerformanceRepository performanceRepo;

    public PerformanceController(PerformanceRepository performanceRepo) {
        this.performanceRepo = performanceRepo;
    }

    // 1️⃣ Get all performance records of a student
    @GetMapping("/student/{studentId}")
    public List<Performance> getPerformanceByStudent(@PathVariable Integer studentId) {
        return performanceRepo.findByStudentId(studentId);
    }

    // 2️⃣ Get performance of a student for a specific semester
    @GetMapping("/student/{studentId}/semester/{semester}")
    public Performance getPerformanceBySemester(@PathVariable Integer studentId,
                                                 @PathVariable Integer semester) {
        return performanceRepo.findByStudentIdAndSemester(studentId, semester);
    }
}