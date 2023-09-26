package com.hz.userservice.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum UserTypeEnum {
    MANAGER(1,"管理员"),
    TEACHER(2,"教师"),
    STUDENT(3,"学生");

    private final Integer type;
    private final String desc;
}
