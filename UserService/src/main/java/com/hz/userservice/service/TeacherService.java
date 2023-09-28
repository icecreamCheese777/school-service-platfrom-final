package com.hz.userservice.service;

import com.hz.apiservice.model.dto.TeacherDTO;

import java.util.List;

public interface TeacherService {
    List<TeacherDTO> allTeachers();

    TeacherDTO findTeacherById(Integer id);
}
