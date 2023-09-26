package com.yc.eduservice.model.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserCourseEntity {
    private int id;
    private int course_id;
    private String course_name;
    private String course_code;
    private int student_user_id;
    private int teacher_user_id;
    private String student_realname;
    private String teacher_realname;
    private int user_score;
}
