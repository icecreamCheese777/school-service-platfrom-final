package com.yc.eduservice.service.impl;

import com.yc.eduservice.service.Eduservice;
import org.springframework.stereotype.Service;

@Service
public class EduServiceImpl implements Eduservice {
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
    public void checkScore(int courseId, int studentId) {

    }

    @Override
    public void applyReExam(int courseId) {

    }

    @Override
    public void myScore(int id) {

    }
}
