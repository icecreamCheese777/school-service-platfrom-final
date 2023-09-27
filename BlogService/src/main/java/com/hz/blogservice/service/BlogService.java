package com.hz.blogservice.service;

import com.hz.blogservice.model.entity.BlogEntity;

public interface BlogService {
    public  int addBlog(String title,String content ,Integer userId,boolean isAnonymous);

    BlogEntity viewBlog(Integer id);
}
