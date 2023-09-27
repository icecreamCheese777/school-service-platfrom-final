package com.yc.eduservice.service.impl;

import com.yc.eduservice.mapper.CourseMapper;
import com.yc.eduservice.service.Eduservice;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class EduServiceImpl implements Eduservice {
    @Resource
    CourseMapper courseMapper;
    @Override
    public void addCourse(String courseName, String courseCode, int teacherId, int sectionCount, String courseTime, int maxStudentCount, String courseProfile, String textbook, int creditsCount, int allScore, int passScore) {

    }

    @Override
    public void editCourse(int id, String courseName, String courseCode, int teacherId, int sectionCount, String courseTime, int maxStudentCount, String courseProfile, String textbook, int creditsCount, int allScore, int passScore) {

    }

    @Override
    public void deleteCourse(int id) {

    }

    @Override
    public void viewCourse(int id) {

    }

    @Override
    public void viewSelectedStudents(int id) {

    }

    @Override
    public void checkScore(int courseId, int studentId, int userScore) {

    }

    @Override
    public void applyReExam(int courseId) {

    }

    @Override
    public void myScore(int studentId) {

    }
}
