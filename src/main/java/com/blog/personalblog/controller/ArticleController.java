package com.blog.personalblog.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.blog.personalblog.common.Result;
import com.blog.personalblog.entity.Article;
import com.blog.personalblog.service.ArticleService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/article")
@CrossOrigin("*")
public class ArticleController {

    @Resource
    private ArticleService articleService;

    // 查询文章列表
    @GetMapping("/list")
    public Result<IPage<Article>> getList() {
        // 固定第一页，每页10条（可按需修改或接收参数）
        IPage<Article> page = articleService.page(new Page<>(1, 10));
        return Result.success(page);
    }

    // 发布文章
    @PostMapping("/add")
    public Result<Article> add(@RequestBody Article article) {
        boolean saved = articleService.save(article);
        if (saved) {
            return Result.success("发布成功", article);
        } else {
            return Result.badRequest("发布失败，请重试");
        }
    }

    // 删除文章
    @DeleteMapping("/delete/{id}")
    public Result<Boolean> del(@PathVariable Integer id) {
        boolean removed = articleService.removeById(id);
        if (removed) {
            return Result.success("删除成功", true);
        } else {
            return Result.badRequest("删除失败，文章可能不存在");
        }
    }
}