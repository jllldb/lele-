package com.blog.personalblog.controller;

import com.blog.personalblog.common.Result;
import com.blog.personalblog.entity.User;
import com.blog.personalblog.service.UserService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/user")
@CrossOrigin("*")
public class UserController {

    @Resource
    private UserService userService;

    @PostMapping("/login")
    public Result<User> login(@RequestBody User user) {
        User loginUser = userService.login(user.getUsername(), user.getPassword());
        if (loginUser != null) {
            // 登录成功，清除密码避免返回前端
            loginUser.setPassword(null);
            return Result.success("登录成功", loginUser);
        } else {
            // 登录失败：用户名或密码错误
            return Result.unauthorized("用户名或密码错误");
        }
    }

    @PostMapping("/register")
    public Result<Boolean> register(@RequestBody User user) {
        boolean success = userService.register(user);
        if (success) {
            return Result.success("注册成功", true);
        } else {
            return Result.badRequest("用户名已存在");
        }
    }
}