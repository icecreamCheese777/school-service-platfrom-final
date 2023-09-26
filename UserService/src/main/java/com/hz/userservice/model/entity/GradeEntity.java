package com.hz.userservice.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GradeEntity {
    private int grade_id;
    private String grade_name;
    private String grade_year;
}
