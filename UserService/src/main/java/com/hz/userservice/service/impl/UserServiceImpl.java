package com.hz.userservice.service.impl;

import com.hz.userservice.helper.StringHelper;
import com.hz.userservice.mapper.UserMapper;
import com.hz.userservice.model.entity.UserEntity;
import com.hz.userservice.service.UserService;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class UserServiceImpl implements UserService {
    @Resource
    private UserMapper userMapper;

    @Resource
    private RedisTemplate redisTemplate;
    @Override
    public void addUser(String username, String realname, String student_id, String password, int userType) {
        UserEntity userEntity=new UserEntity();
        userEntity.setUsername(username);
        userEntity.setRealname(realname);
        userEntity.setStudent_id(student_id);

        String pwd_salt= UUID.randomUUID().toString().replace("-","");
        String pwd= StringHelper.generateMD5(password+pwd_salt);

        userEntity.setPwd(pwd);
        userEntity.setPwd_salt(pwd_salt);
        userEntity.setPwd_error_count(0);
        userEntity.setPwd_valid_date(System.currentTimeMillis()+7*24*3600*1000);
        userEntity.setUser_type(userType);
        userEntity.setClass_id(0);
        userEntity.setGrade_id(0);

        userMapper.addUser(userEntity);
    }

    @Override
    public List<UserEntity> findAll() {
        return userMapper.allUser();
    }

    @Override
    public UserEntity findById(int id) {
        return userMapper.findById(id);
    }

    @Override
    public void deleteUser(int userId) {
        userMapper.deleteUserById(userId);
    }

    @Override
    public Boolean login(String username, String password) {
        UserEntity userEntity = userMapper.findByUsername(username);
        if (userEntity==null){
            return false;
        }

        String pwdSalt = userEntity.getPwd_salt();
        String pwd=userEntity.getPwd();
        String inputPwd=StringHelper.generateMD5(password+pwdSalt);

        if (!inputPwd.equals(pwd)){
            return false;
        }

        redisTemplate.opsForValue().set("session_"+username,userEntity.toString(),10, TimeUnit.MINUTES);
        return true;
    }

    @Override
    public Boolean isLogin(String username) {
        if (redisTemplate.opsForValue().get("session_"+username)==null){
            return false;
        }
        return true;
    }
}
