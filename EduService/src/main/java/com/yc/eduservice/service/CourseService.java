package com.yc.eduservice.service;

import com.yc.eduservice.model.entities.CourseEntity;

import java.util.List;

public interface CourseService {
    int addCourse(String courseName, String courseCode, Integer teacherId,
                  Integer sectionCount, String courseTime, Integer maxStudentCount,
                  String courseProfile, String textbook, Integer creditsCount, Integer allScore, Integer passScore);
    List<CourseEntity>allCourse();
}
