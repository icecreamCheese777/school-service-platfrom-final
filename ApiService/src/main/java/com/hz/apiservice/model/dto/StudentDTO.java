package com.hz.apiservice.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class StudentDTO {
    private int id;
    private String username;
    private String realname;
    private String studentId;
    private Integer gradeId;
    private String gradeName;
    private String gradeYear;
    private Integer classId;
    private String className;

}
