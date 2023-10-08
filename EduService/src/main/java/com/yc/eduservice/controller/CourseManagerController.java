package com.yc.eduservice.controller;

import com.hz.apiservice.model.request.ApiResponse;
import com.yc.eduservice.service.CourseService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/course-manager")
public class CourseManagerController {
    @Resource
    CourseService courseService;
    @PostMapping("/add-course")
    public String addCourse(@RequestParam("courseName") String courseName, @RequestParam("courseCode") String courseCode,
                            @RequestParam("teacherId") int teacherId, @RequestParam("sectionCount") int sectionCount,
                            @RequestParam("courseTime") String courseTime, @RequestParam("maxStudentCount") int maxStudentCount,
                            @RequestParam("courseProfile") String courseProfile, @RequestParam("textbook") String textbook,
                            @RequestParam("creditsCount") int creditsCount, @RequestParam("allScore") int allScore,
                            @RequestParam("passScore") int passScore) {
        int add = courseService.addCourse(courseName, courseCode, teacherId,
                sectionCount, courseTime, maxStudentCount, courseProfile,
                textbook, creditsCount, allScore, passScore);
        return add > 0 ? ApiResponse.ok(add) : ApiResponse.intError();
    }
}
