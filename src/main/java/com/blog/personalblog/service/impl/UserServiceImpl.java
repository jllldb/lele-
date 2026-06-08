package com.blog.personalblog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.blog.personalblog.entity.User;
import com.blog.personalblog.mapper.UserMapper;
import com.blog.personalblog.service.UserService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class UserServiceImpl implements UserService {

    @Resource
    private UserMapper userMapper;

    // 【绝杀】只有数据库里的 admin 能登录
    @Override
    public User login(String username, String password) {
        System.out.println("前端输入账号：" + username);
        System.out.println("前端输入密码：" + password);

        // 1. 去数据库查这个用户
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, username);
        User user = userMapper.selectOne(wrapper);

        // 2. 查不到 → 登录失败
        if (user == null) {
            System.out.println("用户不存在！");
            return null;
        }

        // 3. 密码不对 → 登录失败
        if (!user.getPassword().equals(password)) {
            System.out.println("密码错误！");
            return null;
        }

        // 4. 只有完全正确 → 登录成功
        System.out.println("登录成功！");
        return user;
    }

    // 注册
    @Override
    public boolean register(User user) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, user.getUsername());
        User exist = userMapper.selectOne(wrapper);
        if (exist != null) {
            return false;
        }
        return userMapper.insert(user) > 0;
    }
}