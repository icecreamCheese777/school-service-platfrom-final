package com.yc.eduservice.controller;

import com.yc.eduservice.model.entities.CourseEntity;
import com.yc.eduservice.service.Eduservice;
import feign.Param;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
public class EduController {
    @Resource
    Eduservice eduservice;

    @PostMapping("/edu-manager/add-course")
    public String addCourse(@RequestParam("courseName") String courseName, @RequestParam("courseCode") String courseCode,
                            @RequestParam("teacherId") int teacherId, @RequestParam("sectionCount") int sectionCount,
                            @RequestParam("courseTime") String courseTime, @RequestParam("maxStudentCount") int maxStudentCount,
                            @RequestParam("courseProfile") String courseProfile, @RequestParam("textbook") String textbook,
                            @RequestParam("creditsCount") int creditsCount, @RequestParam("allScore") int allScore,
                            @RequestParam("passScore") int passScore) {
        eduservice.addCourse(courseName, courseCode, teacherId, sectionCount, courseTime, maxStudentCount, courseProfile, textbook, creditsCount, allScore, passScore);
        return "success";
    }

    @PostMapping("/edu-manager/edit-course")
    public String editCourse(@RequestParam("id") int id, @RequestParam("courseName") String courseName,
                             @RequestParam("courseCode") String courseCode, @RequestParam("courseName") int teacherId,
                             @RequestParam("sectionCount") int sectionCount, @RequestParam("courseName") String courseTime,
                             @RequestParam("maxStudentCount") int maxStudentCount, @RequestParam("courseName") String courseProfile,
                             @RequestParam("textbook") String textbook, @RequestParam("courseName") int creditsCount,
                             @RequestParam("allScore") int allScore, @RequestParam("courseName") int passScore) {
        eduservice.editCourse(id, courseName, courseCode, teacherId, sectionCount, courseTime, maxStudentCount, courseProfile, textbook, creditsCount, allScore, passScore);
        return "success";
    }

    @PostMapping("/edu-manager/delete-course")
    public String deleteCourse(int id) {
        eduservice.deleteCourse(id);
        return "success";
    }

    @PostMapping("/edu-manager/view-course")
    public String viewCourse(int id) {
        eduservice.viewCourse(id);
        return "success";
    }

    @PostMapping("/edu-manager/view-selected-students")
    public String viewSelectedStudents(int id) {
        eduservice.viewSelectedStudents(id);
        return "success";
    }

    @PostMapping("/edu-managerr/check-score")
    public String checkScore(@RequestParam("allScore") int courseId, @RequestParam("allScore") int studentId,@RequestParam("user_score")int userScore) {
        eduservice.checkScore(courseId, studentId,userScore);
        return "success";
    }

    @PostMapping("/edu-studentr/apply-re-exam")
    public String applyReExam(int courseId, int studentId) {
        eduservice.applyReExam(courseId,studentId);
        return "success";
    }

    @PostMapping("/edu-student/my-score")
    public String myScore(int studentId) {
        eduservice.myScore(studentId);
        return "success";
    }
}
