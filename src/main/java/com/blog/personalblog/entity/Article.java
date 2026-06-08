package com.blog.personalblog.entity;

import lombok.Data;
import java.time.LocalDateTime;
@Data
public class Article {
    private Integer id;
    private String title;
    private String content;
    private Integer categoryId;
    private LocalDateTime createTime;
}