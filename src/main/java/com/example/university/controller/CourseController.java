package com.example.university.controller;

import com.example.university.entity.*;
import com.example.university.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseRepository courseRepository;

    @PostMapping
    public Course create(@RequestBody Course course) {
        return courseRepository.save(course);
    }

    @PostMapping("/{courseId}/lessons")
    public Course addLesson(@PathVariable Long courseId, @RequestBody Lesson lesson) {
        Course course = courseRepository.findById(courseId).orElseThrow();
        course.addLesson(lesson);
        return courseRepository.save(course);
    }

    @GetMapping("/{id}")
    public Course get(@PathVariable Long id) {
        return courseRepository.findById(id).orElseThrow();
    }
}