package com.example.courseservice.service;

import com.example.courseservice.client.StudentClient;
import com.example.courseservice.dto.FullCourse;
import com.example.courseservice.dto.StudentDto;
import com.example.courseservice.model.Course;
import com.example.courseservice.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    private final CourseRepository courseRepository;
    private final StudentClient studentClient;

    public CourseService(CourseRepository courseRepository, StudentClient studentClient) {
        this.courseRepository = courseRepository;
        this.studentClient = studentClient;
    }

    public Course getCourseById(Long id){
        return courseRepository.findById(id).orElseThrow(() -> new RuntimeException("course not found"));
    }


    public Course  createCourse(Course course){
        return courseRepository.save(course);
    }

    public FullCourse getFullCourseData(Long courseId){
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new RuntimeException("course not found"));

        List<StudentDto> studentByCourseId = studentClient.getStudentByCourseId(course.getId());
        return new FullCourse(course,studentByCourseId);

    }

    public void deleteCourseById(Long id){
        courseRepository.deleteById(id);
    }
    public List<Course> findFullCourseData(){
        return courseRepository.findAll();
    }

}
