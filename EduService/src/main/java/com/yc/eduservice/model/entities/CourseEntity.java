package com.yc.eduservice.model.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseEntity {
    private int id;
    private String course_name;
    private String course_code;
    private String teacher_realname;
    private int teacher_user_id;
    private int section_count;
    private String course_time;
    private int max_student_count;
    private String course_profile;
    private String textbook;
    private int credits_count;
    private int all_score;
    private int pass_score;
}
