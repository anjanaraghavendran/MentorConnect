package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "student")
public class Student {

    @Id
    @Column(name = "student_id")
    public Integer studentId;

    @Column(name = "name", nullable = false, length = 100)
    public String name;

    @Column(name = "department", length = 100)
    public String department;

    @Column(name = "year")
    public Integer year;

    // if you already added user_id column to student table
    @Column(name = "user_id", unique = true)
    public Integer userId;
}