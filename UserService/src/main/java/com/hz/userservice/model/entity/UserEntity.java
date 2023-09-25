package com.hz.userservice.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserEntity {
    private int id;
    private String username;
    private String realname;
    private String student_id;
    private String pwd_salt;
    private String pwd;
    private long pwd_valid_date;
    private int user_type;
    private int pwd_error_count;
    private int grade_id;
    private int class_id;

}
