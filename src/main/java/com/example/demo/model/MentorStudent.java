package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "mentor_student")
public class MentorStudent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer id;

    @Column(name = "mentor_id", nullable = false)
    public Integer mentorId;

    @Column(name = "student_id", nullable = false, unique = true)
    public Integer studentId;

    @Column(name = "assigned_at")
    public LocalDateTime assignedAt;
}