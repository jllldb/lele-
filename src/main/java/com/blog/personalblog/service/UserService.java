package com.blog.personalblog.service;

import com.blog.personalblog.entity.User;

public interface UserService {
    User login(String username, String password);
    boolean register(User user);
}