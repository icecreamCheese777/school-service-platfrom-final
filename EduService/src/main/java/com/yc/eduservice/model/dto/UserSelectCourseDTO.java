package com.yc.eduservice.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserSelectCourseDTO {
    private Integer courseId;
    private String CourseName;
    private String CourseCode;
    private String teacherRealname;
    private Integer sectionCount;
    private String courseTime;
    private String courseProfile;
    private String textbook;
    private Integer CreditsCount;
    private Integer allScore;
    private Integer passScore;
    private Integer myScore;
}
