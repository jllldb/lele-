package com.blog.personalblog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.blog.personalblog.entity.Article;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ArticleMapper extends BaseMapper<Article> {}