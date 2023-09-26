package com.hz.userservice.controller;

import com.hz.userservice.model.entity.UserEntity;
import com.hz.userservice.service.UserService;
import org.springframework.jms.core.JmsMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.jms.Queue;
import java.util.List;

@RestController
public class UserController {
    @Resource
    UserService userService;
    @Resource
    JmsMessagingTemplate jmsMessagingTemplate;
    @Resource
    Queue queue;

    @PostMapping("/user/add")
    public String addUser(@RequestParam("username") String username, @RequestParam("realname") String realname,
                          @RequestParam("studentId") String studentId, @RequestParam("password") String password,
                          @RequestParam("userType") int userType) {

        userService.addUser(username, realname, studentId, password, userType);
        jmsMessagingTemplate.convertAndSend(queue,"try to add "+username);

        return "success";
    }

    @GetMapping("/user/findAll")
    public List<UserEntity> findAll() {
        jmsMessagingTemplate.convertAndSend(queue,"try to find all user ");
        return userService.findAll();
    }

    @DeleteMapping("/user/delete")
    public String deleteUser(@RequestParam("userId") int userId) {
        userService.deleteUser(userId);
        jmsMessagingTemplate.convertAndSend(queue,"try to delete "+userId);
        return "success";
    }

    @PostMapping("/user/login")
    public String login(@RequestParam("username") String username, @RequestParam("password") String password) {
        jmsMessagingTemplate.convertAndSend(queue,username+" try to login");

        return userService.login(username, password) ? "login success" : "error username or password";
    }

    @GetMapping("user/isLogin")
    public String isLogin(@RequestParam("username") String username){
        jmsMessagingTemplate.convertAndSend(queue,"try to check login or not "+username);
        return userService.isLogin(username)?"user has login":"not login";
    }
}
