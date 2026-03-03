package com.example.university.controller;

import com.example.university.entity.*;
import com.example.university.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @PostMapping // Task 3.1
    public Student create(@RequestBody Student student) {
        if (student.getStudentProfile() != null) {
            student.getStudentProfile().setStudent(student);
        }
        return studentRepository.save(student);
    }

    @PostMapping("/{sId}/courses/{cId}")
    public void enroll(@PathVariable Long sId, @PathVariable Long cId) {
        Student s = studentRepository.findById(sId).orElseThrow();
        Course c = courseRepository.findById(cId).orElseThrow();
        s.addCourse(c);
        studentRepository.save(s);
    }

    @GetMapping("/{id}")
    public Student get(@PathVariable Long id) {
        return studentRepository.findById(id).orElseThrow();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        studentRepository.deleteById(id);
    }
}