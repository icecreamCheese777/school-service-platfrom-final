package com.hz.userservice.service;

import com.hz.userservice.model.entity.UserEntity;

import java.util.List;

public interface UserService {
    void addUser(String username,String realname,String student_id,String pwd,int userType );

    List<UserEntity> findAll();

    UserEntity findById(int id);

    void deleteUser(int userId);

    Boolean login(String username,String password);

    Boolean isLogin(String username);
}
