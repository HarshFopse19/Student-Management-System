package com.example.student_management_system.dto;

import com.example.student_management_system.entity.Address;
import com.example.student_management_system.entity.Course;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class StudentDto {

    private Long id;

    private String name;

    private LocalDate dateOfBirth;

    private String gender;

    private String studentCode;

    private String email;

    private String mobileNumber;

    private String parentName;

    private List<Address> addresses;

    private List<Course> courses;
}