package com.yc.eduservice.mapper;

import com.yc.eduservice.model.entities.CourseEntity;
import com.yc.eduservice.service.Eduservice;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface CourseMapper {
    @Insert("insert into courses values (null, #{username}, #{realname}, #{student_id}, #{pwd_salt}, #{pwd}, #{pwd_valid_date}, #{user_type}, #{pwd_error_count}, #{class_id}, #{grade_id})")
    public void addCourse(CourseEntity courseEntity);

}
