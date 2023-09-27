package com.hz.blogservice.controller;


import com.hz.apiservice.model.request.ApiResponse;
import com.hz.blogservice.service.BlogService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/blog")
public class BlogController {

    @Resource
    BlogService blogService;
    @PostMapping("/add-blog")
    public String addBlog(@RequestParam("title") String title, @RequestParam("content") String content,
                          @RequestParam("userId") Integer userId,@RequestParam ("anonymous") Integer isAnonymous) {
        int add = blogService.addBlog(title, content, userId, isAnonymous == 1);
        return add > 0 ? ApiResponse.ok(add) : ApiResponse.intError();
    }
}
