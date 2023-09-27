package com.hz.blogservice.mapper;

import com.hz.blogservice.model.entity.BlogEntity;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BlogMapper {

    @Insert("insert into blogs values (null,#{title},#{content},#{author_id},#{author_username},#{author_realname},#{publish_tim e},#{is_anonymous},#{anonymous_name})")
    int addBlog(BlogEntity blogEntity);

}
