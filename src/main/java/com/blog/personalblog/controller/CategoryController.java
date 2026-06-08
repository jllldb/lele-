package com.blog.personalblog.controller;

import com.blog.personalblog.common.Result;
import com.blog.personalblog.entity.Category;
import com.blog.personalblog.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
@CrossOrigin
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // 新增分类
    @PostMapping("/add")
    public Result<Category> add(@RequestBody Category category) {
        boolean saved = categoryService.save(category);
        if (saved) {
            return Result.success("添加成功", category);
        } else {
            return Result.badRequest("添加失败，请重试");
        }
    }

    // 获取分类列表
    @GetMapping("/list")
    public Result<List<Category>> list() {
        List<Category> list = categoryService.list();
        return Result.success(list);
    }

    // 删除分类
    @DeleteMapping("/delete/{id}")
    public Result<Boolean> delete(@PathVariable Integer id) {
        boolean removed = categoryService.removeById(id);
        if (removed) {
            return Result.success("删除成功", true);
        } else {
            return Result.badRequest("删除失败，分类可能不存在");
        }
    }
}