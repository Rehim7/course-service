package com.example.courseservice.dto;

import lombok.Data;

@Data
public class StudentDto {
    private Long id;
    private String name;
    private String surname;
    private String email;
    private Long courseId;
}
