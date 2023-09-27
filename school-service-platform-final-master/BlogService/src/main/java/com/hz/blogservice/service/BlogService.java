package com.hz.blogservice.service;

public interface BlogService {
    public  int addBlog(String title,String content ,Integer userId,boolean isAnonymous);
}
