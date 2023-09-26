package com.hz.apiservice.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

@Data
@AllArgsConstructor
@Getter
public class TeacherDTO {
    private Integer id;
    private String username;
    private String realname;
    private String schoolId;

}
