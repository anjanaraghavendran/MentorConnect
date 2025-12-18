package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "mentor")
public class Mentor {

    @Id
    @Column(name = "mentor_id")
    public Integer mentorId;

    @Column(name = "name", nullable = false, length = 100)
    public String name;

    @Column(name = "department", length = 100)
    public String department;

    @Column(name = "max_students")
    public Integer maxStudents;

    @Column(name = "mentor_rating", precision = 2, scale = 1)
    public BigDecimal mentorRating;

    // if you already added user_id column to mentor table
    @Column(name = "user_id", unique = true)
    public Integer userId;
}