package com.example.courseservice.dto;

import com.example.courseservice.model.Course;
import lombok.Data;

import java.util.List;

@Data
public class FullCourse {

    private Course course;
    private List<StudentDto> students;

    public FullCourse(Course course, List<StudentDto> studentByCourseId) {
        this.course = course;
        this.students = studentByCourseId;
    }
}
