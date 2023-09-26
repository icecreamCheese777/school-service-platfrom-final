package com.hz.userservice.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClassEntity {
    private int class_id;
    private String class_name;
    private int grade_id;
    private String grade_name;
    private String grade_year;
}
