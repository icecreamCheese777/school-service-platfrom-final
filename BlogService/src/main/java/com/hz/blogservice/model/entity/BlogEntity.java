package com.hz.blogservice.model.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BlogEntity {

    private Integer id;

    private String title;

    private String content;

    private Integer author_id;

    private String author_username;

    private String author_realname;

    private Long publish_time;

    private int is_anonymous;

    private String anonymous_name;


}
