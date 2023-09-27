package com.hz.blogservice.controller;


import com.hz.apiservice.model.request.ApiResponse;
import com.hz.blogservice.model.entity.BlogEntity;
import com.hz.blogservice.service.BlogService;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/view-blog")
    public String viewBlog(@RequestParam("id") Integer id) {
        BlogEntity blog = blogService.viewBlog(id);
        return blog != null ? ApiResponse.ok(blog) : ApiResponse.resNotFound();
    }

    @GetMapping("/del-blog")
    public String delBlog(@RequestParam("id") Integer id) {
        int del = blogService.delBlog(id);
        return del >0 ? ApiResponse.ok(del) : ApiResponse.intError();
    }

    @GetMapping("/edit-blog")
    public String editBlog(@RequestParam("id") Integer id,@RequestParam("title") String title, @RequestParam("content") String content) {
        int edit = blogService.editBlog(id,title,content);
        return edit >0 ? ApiResponse.ok(edit) : ApiResponse.intError();
    }
}
