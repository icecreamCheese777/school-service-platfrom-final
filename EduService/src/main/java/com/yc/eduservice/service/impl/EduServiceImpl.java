package com.yc.eduservice.service.impl;

import com.yc.eduservice.mapper.CourseMapper;
import com.yc.eduservice.model.entities.CourseEntity;
import com.yc.eduservice.service.Eduservice;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class EduServiceImpl implements Eduservice {
    @Resource
    CourseMapper courseMapper;



    @Override
    public int addCourse(String courseName, String courseCode, Integer teacherId, Integer sectionCount, String courseTime, Integer maxStudentCount, String courseProfile, String textbook, Integer creditsCount, Integer allScore, Integer passScore) {
        CourseEntity courseEntity=new CourseEntity();
        courseEntity.setCourse_name(courseName);
        courseEntity.setCourse_code(courseCode);
        courseEntity.setSection_count(sectionCount);
        courseEntity.setCourse_time(courseTime);
        courseEntity.setMax_student_count(maxStudentCount);
        courseEntity.setCourse_profile(courseProfile);
        courseEntity.setTextbook(textbook);
        courseEntity.setCredits_count(creditsCount);
        courseEntity.setAll_score(allScore);
        courseEntity.setPass_score(passScore);
        /*test data*/
        courseEntity.setTeacher_user_id(teacherId);
        courseEntity.setTeacher_realname("yc");
        return courseMapper.addCourse(courseEntity);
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
