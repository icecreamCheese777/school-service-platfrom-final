package com.yc.eduservice.service;

import com.yc.eduservice.model.entities.CourseEntity;
import com.yc.eduservice.model.entities.UserCourseEntity;

import java.util.List;
import java.util.Map;

public interface Eduservice {

    int addCourse(String courseName, String courseCode, Integer teacherId,
                  Integer sectionCount, String courseTime, Integer maxStudentCount,
                   String courseProfile, String textbook, Integer creditsCount, Integer allScore, Integer passScore);

    void editCourse(int id, String courseName,String courseCode,int teacherId,
                    int sectionCount,String courseTime,int maxStudentCount,
                    String courseProfile,String textbook,int creditsCount,int allScore,int passScore);

    int deleteCourse(int id);

    CourseEntity viewCourse(int id);

    Map viewSelectedStudents(int id);

    void checkScore(int courseId, int studentId,int userScore);

    String  applyReExam(int courseId,int studentId);

    Map myScore(int studentId);

    int selectCourse(int courseId,int studentId);
    int cancelCourse(int courseId,int studentId);
}
