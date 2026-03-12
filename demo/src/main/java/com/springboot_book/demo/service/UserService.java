package com.springboot_book.demo.service;

import com.springboot_book.demo.domain.Result;
import com.springboot_book.demo.domain.User;
import org.springframework.stereotype.Service;

public interface UserService {
    /**
     * 根据用户名获取用户信息
     */
    Result getUserByUsername(String username);

    /**
     * 根据手机号获取用户信息
     */
    Result getUserByPhone(String phone);

    /**
     * 根据邮箱获取用户信息
     */
    Result getUserByEmail(String email);

    /**
     * 获取所有用户信息
     */
    Result getAllUser();

    /**
     * 添加用户
     */
    Result addUser(User user);

    /**
     * 更新用户信息
     */
    Result updateUser(User user);

    /**
     * 删除用户
     */
    Result deleteUser(String username);

    /**
     * 登录
     */
    Result login(String username, String password);

    /**
     * 注册
     */
    Result register(User user);

    /**
     * 修改密码
     */
    Result updatePassword(String username, String oldPassword, String newPassword);
}
