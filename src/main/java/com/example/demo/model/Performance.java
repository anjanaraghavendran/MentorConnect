package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "performance")
public class Performance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "performance_id")
    public Integer performanceId;

    @Column(name = "student_id", nullable = false)
    public Integer studentId;

    @Column(name = "semester", nullable = false)
    public Integer semester;

    @Column(name = "cgpa", precision = 3, scale = 2)
    public BigDecimal cgpa;

    @Column(name = "attendance_percentage", precision = 5, scale = 2)
    public BigDecimal attendancePercentage;

    @Column(name = "remarks")
    public String remarks;

    @Column(name = "updated_at")
    public LocalDateTime updatedAt;
}