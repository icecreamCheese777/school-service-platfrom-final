package com.yc.eduservice.mapper;

import com.yc.eduservice.model.entities.CourseEntity;
import com.yc.eduservice.model.entities.UserCourseEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface UserCourseMapper {
//    查看选择课程的学生的列表
    @Select("SELECT * FROM user_courses WHERE course_id = #{course_id}")
    public List<UserCourseEntity> viewSelectedStudents(int course_id);
    /*user_courses*/
    @Update("UPDATE user_courses SET user_score=#{user_score} WHERE course_id=#{course_id} AND student_user_id=#{student_user_id}")
    public void checkScore(@Param("course_id") int courseId,@Param("student_user_id") int studentId,@Param("user_score")int userScore);
    @Select("SELECT user_score FROM user_courses WHERE course_id=#{course_id} AND student_user_id=#{student_user_id}")
    public List<CourseEntity> applyReExam(@Param("course_id") int courseId, @Param("student_user_id") int studentId);
    @Select("SELECT course_name ,user_score FROM user_courses WHERE  student_user_id= #{studentId}")
    public List<CourseEntity> myScore(int studentId);
}
