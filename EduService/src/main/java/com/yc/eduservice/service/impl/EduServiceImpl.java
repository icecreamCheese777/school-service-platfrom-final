package com.yc.eduservice.service.impl;

import com.alibaba.fastjson2.JSON;
import com.hz.apiservice.client.TeacherApi;
import com.hz.apiservice.model.dto.TeacherDTO;
import com.hz.apiservice.model.enums.ApiResponseCodeEnum;
import com.hz.apiservice.model.request.ApiResponse;
import com.yc.eduservice.mapper.CourseMapper;
import com.yc.eduservice.mapper.UserCourseMapper;
import com.yc.eduservice.model.entities.CourseEntity;
import com.yc.eduservice.model.entities.UserCourseEntity;
import com.yc.eduservice.service.Eduservice;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EduServiceImpl implements Eduservice {
    @Resource
    CourseMapper courseMapper;
    @Resource
    UserCourseMapper userCourseMapper;
    @Resource
    TeacherApi teacherApi;

    @Override
    public int addCourse(String courseName, String courseCode, Integer teacherId, Integer sectionCount, String courseTime, Integer maxStudentCount, String courseProfile, String textbook, Integer creditsCount, Integer allScore, Integer passScore) {
        CourseEntity courseEntity = new CourseEntity();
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
//        courseEntity.setTeacher_user_id(teacherId);
//        courseEntity.setTeacher_realname("yc");
        ApiResponse apiResponse= JSON.parseObject(teacherApi.getTeacherInfo(teacherId),ApiResponse.class);
//        System.out.println(apiResponse.toString());
        if (!apiResponse.getCode().equals(ApiResponseCodeEnum.SUCCESS.getCode())){
//            System.out.println("no add");
            return 0;
        }
        TeacherDTO teacherDTO=JSON.parseObject(JSON.toJSONString(apiResponse.getData()),TeacherDTO.class);
        courseEntity.setTeacher_user_id(teacherId);
        courseEntity.setTeacher_realname(teacherDTO.getRealname());
//        System.out.println("add success");
        return courseMapper.addCourse(courseEntity);
    }

    @Override
    public void editCourse(int id, String courseName, String courseCode, int teacherId, int sectionCount, String courseTime, int maxStudentCount, String courseProfile, String textbook, int creditsCount, int allScore, int passScore) {
        CourseEntity courseEntity = new CourseEntity();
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
//        courseEntity.setTeacher_user_id(teacherId);
//        courseEntity.setTeacher_realname("yc");
        ApiResponse apiResponse= JSON.parseObject(teacherApi.getTeacherInfo(teacherId),ApiResponse.class);
        if (!apiResponse.getCode().equals(ApiResponseCodeEnum.SUCCESS.getCode())){
            System.out.println("edit fail");
        }
        TeacherDTO teacherDTO=JSON.parseObject(JSON.toJSONString(apiResponse.getData()),TeacherDTO.class);
        courseEntity.setTeacher_user_id(teacherId);
        courseEntity.setTeacher_realname(teacherDTO.getRealname());
//        System.out.println("edit success");
        courseMapper.editCourse(courseEntity);
    }

    @Override
    public int deleteCourse(int id) {
        int i = 0;
        try {
            i = courseMapper.deleteCourse(id);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return i;
    }

    @Override
    public CourseEntity viewCourse(int id) {
        return courseMapper.viewCourse(id).get(0);
    }

    @Override
    public Map viewSelectedStudents(int id) {
        Map<Integer, String > map = new HashMap<>();
        for (UserCourseEntity userCourseEntity : userCourseMapper.viewSelectedStudents(id)) {
            map.put(userCourseEntity.getStudent_user_id(), userCourseEntity.getStudent_realname());
        }
        return map;
    }

    @Override
    public void checkScore(int courseId, int studentId, int userScore) {
        try {
            userCourseMapper.checkScore(courseId, studentId, userScore);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public String applyReExam(int courseId, int studentId) {
        CourseEntity courseEntities = viewCourse(courseId);
        int userScore = userCourseMapper.applyReExam(courseId, studentId);
        if (userScore != 0) {
            if (userScore >= courseEntities.getPass_score()) {
                return "pass";
            } else {
                return "re";
            }
        } else {
            return "no test";
        }
    }

    @Override
    public Map myScore(int studentId) {
//        List<UserCourseEntity>userCourseEntities=userCourseMapper.myScore(studentId);
        Map<String, Integer> map = new HashMap<>();
        for (UserCourseEntity userCourseEntity : userCourseMapper.myScore(studentId)) {
            map.put(userCourseEntity.getCourse_name(), userCourseEntity.getUser_score());
        }
        return map;
//        return userCourseMapper.myScore(studentId);
    }
}
