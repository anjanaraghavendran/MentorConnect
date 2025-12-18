package com.example.demo.controller;

import com.example.demo.model.Mentor;
import com.example.demo.model.MentorStudent;
import com.example.demo.model.Student;
import com.example.demo.repo.MentorRepository;
import com.example.demo.repo.MentorStudentRepository;
import com.example.demo.repo.StudentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final MentorRepository mentorRepo;
    private final StudentRepository studentRepo;
    private final MentorStudentRepository mentorStudentRepo;

    public AdminController(MentorRepository mentorRepo,
                           StudentRepository studentRepo,
                           MentorStudentRepository mentorStudentRepo) {
        this.mentorRepo = mentorRepo;
        this.studentRepo = studentRepo;
        this.mentorStudentRepo = mentorStudentRepo;
    }

    @GetMapping("/mentors")
    public List<Mentor> getAllMentors() {
        return mentorRepo.findAll();
    }

    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    @GetMapping("/mentors/{mentorId}/students")
    public List<Student> getStudentsByMentor(@PathVariable Integer mentorId) {

        List<MentorStudent> mappings = mentorStudentRepo.findByMentorId(mentorId);

        List<Student> students = new ArrayList<>();

        for (MentorStudent ms : mappings) {
            
            Integer sid = ms.studentId; 
            studentRepo.findById(sid).ifPresent(students::add);
        }

        return students;
    }
}