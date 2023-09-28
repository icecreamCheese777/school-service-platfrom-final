package com.yc.eduservice.controller;

import com.hz.apiservice.model.request.ApiResponse;
import com.yc.eduservice.model.entities.CourseEntity;
import com.yc.eduservice.model.entities.UserCourseEntity;
import com.yc.eduservice.service.Eduservice;
import feign.Param;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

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
        int add = eduservice.addCourse(courseName, courseCode, teacherId,
                sectionCount, courseTime, maxStudentCount, courseProfile,
                textbook, creditsCount, allScore, passScore);
        return add > 0 ? ApiResponse.ok(add) : ApiResponse.intError();
    }

    @PostMapping("/edu-manager/edit-course")
    public String editCourse(@RequestParam("id") int id, @RequestParam("courseName") String courseName,
                             @RequestParam("courseCode") String courseCode, @RequestParam("teacherId") int teacherId,
                             @RequestParam("sectionCount") int sectionCount, @RequestParam("courseTime") String courseTime,
                             @RequestParam("maxStudentCount") int maxStudentCount, @RequestParam("courseProfile") String courseProfile,
                             @RequestParam("textbook") String textbook, @RequestParam("creditsCount") int creditsCount,
                             @RequestParam("allScore") int allScore, @RequestParam("passScore") int passScore) {
        eduservice.editCourse(id, courseName, courseCode, teacherId, sectionCount, courseTime, maxStudentCount, courseProfile, textbook, creditsCount, allScore, passScore);
        return "success";
    }

    @PostMapping("/edu-manager/delete-course")
    public String deleteCourse(int id) {
        eduservice.deleteCourse(id);
        return "success";
    }

    @PostMapping("/edu-manager/view-course")
    public CourseEntity viewCourse(int id) {
        return eduservice.viewCourse(id);

    }

    @PostMapping("/edu-manager/view-selected-students")
    public Map viewSelectedStudents(int id) {
        return eduservice.viewSelectedStudents(id);
    }

    @PostMapping("/edu-manager/check-score")
    public String checkScore(@RequestParam("courseId") int courseId, @RequestParam("studentId") int studentId, @RequestParam("userScore") int userScore) {
        eduservice.checkScore(courseId, studentId, userScore);
        return "success";
    }

    @PostMapping("/edu-student/apply-re-exam")
    public String applyReExam(@RequestParam("courseId")int courseId,@RequestParam("studentId") int studentId) {
        return eduservice.applyReExam(courseId, studentId);
    }

    @PostMapping("/edu-student/my-score")
    public Map myScore(int studentId) {
        return eduservice.myScore(studentId);
    }
//学生选课
    @PostMapping("/edu-student/select-course")
    public String selectCourse(@RequestParam("courseId")int courseId,@RequestParam("studentId") int studentId){
        int select=eduservice.selectCourse(courseId,studentId);
        return select>0? ApiResponse.ok(select):ApiResponse.intError();
    }
    @PostMapping("/edu-student/cancel-course")
    public String cancelCourse(@RequestParam("courseId")int courseId,@RequestParam("studentId") int studentId){
        return ApiResponse.ok(eduservice.cancelCourse(courseId,studentId));
    }
}
