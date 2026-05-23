package com.example.student_management_system.controller;

import com.example.student_management_system.dto.CourseDto;
import com.example.student_management_system.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;


    @PostMapping
    public CourseDto addCourse(@RequestBody CourseDto courseDto) {
        return courseService.addCourse(courseDto);
    }


    @GetMapping
    public List<CourseDto> getAllCourses() {
        return courseService.getAllCourses();
    }
}