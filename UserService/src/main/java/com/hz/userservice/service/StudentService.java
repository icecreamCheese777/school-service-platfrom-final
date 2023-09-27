package com.hz.userservice.service;

import com.hz.apiservice.model.dto.StudentDTO;

public interface StudentService {

    StudentDTO getStudentById(Integer id);
}
