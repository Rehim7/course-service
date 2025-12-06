package com.example.courseservice.controller;

import com.example.courseservice.client.StudentClient;
import com.example.courseservice.dto.FullCourse;
import com.example.courseservice.dto.MailRequest;
import com.example.courseservice.model.Course;
import com.example.courseservice.service.CourseService;
import com.example.courseservice.service.MailService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService  courseService;
    private final MailService mailService;


    public CourseController(CourseService courseService, MailService mailService) {
        this.courseService = courseService;
        this.mailService = mailService;
    }

    @PostMapping("/sendMail")
    public void sendMail(@RequestBody MailRequest mailRequest) {
        mailService.sendMail(mailRequest.getTo(), mailRequest.getSubject(), mailRequest.getBody());
    }


    @PostMapping("/createCourse")
    public Course createCourse(@RequestBody Course course) {
        return courseService.createCourse(course);
    }
    @GetMapping("/getFullCourseData/{id}")
    public FullCourse getFullCourseData(@PathVariable Long id) {
       return courseService.getFullCourseData(id);
    }

    @DeleteMapping("/deleteCourseById/{id}")
    public void deleteCourseById(@PathVariable Long id) {
        courseService.deleteCourseById(id);
    }
    @GetMapping("/findCourseById/{id}")
    public Course findCourseById(@PathVariable Long id) {
       return courseService.getCourseById(id);
    }
    @GetMapping("/getAll")
    public List<Course> getAll(){
        return courseService.findFullCourseData();
    }
}
