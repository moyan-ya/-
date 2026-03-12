package com.springboot_book.demo.service.impl;

import cn.hutool.core.util.IdUtil;
import com.springboot_book.demo.dao.UserMapper;
import com.springboot_book.demo.domain.Code;
import com.springboot_book.demo.domain.Result;
import com.springboot_book.demo.domain.User;
import com.springboot_book.demo.service.UserService;
import com.springboot_book.demo.util.JwtUtil;
import com.springboot_book.demo.util.PasswordUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
public class UserServiceimpl implements UserService {
    @Autowired
    private UserMapper userMapper;


    /**
     * Description: 根据用户名查询用户
     */
    @Override
    public Result getUserByUsername(String username) {
        User user = userMapper.getUserByUsername(username);
        if (user == null)
        {
            return new Result(Code.USER_NOT_EXIST, null, "用户不存在");
        }else {
            return new Result(Code.GET_SUCCESS, user, "查询成功");
        }
    }

    /**
     * Description: 根据手机号查询用户
     */
    @Override
    public Result getUserByPhone(String phone) {
        User user = userMapper.getUserByPhone(phone);
        if (user == null)
        {
            return new Result(Code.USER_NOT_EXIST, null, "用户不存在");
        }else {
            return new Result(Code.GET_SUCCESS, user, "查询成功");
        }
    }

    /**
     * Description: 根据邮箱查询用户
     */
    @Override
    public Result getUserByEmail(String email)
        {
        User user = userMapper.getUserByEmail(email);
        if (user == null)
        {
            return new Result(Code.USER_NOT_EXIST, null, "用户不存在");
        }else {
            return new Result(Code.GET_SUCCESS, user, "查询成功");
        }
    }

    /**
     * Description: 查询所有用户
     */
    @Override
    public Result getAllUser() {
        List<User> users = userMapper.getAllUser();
        if (users == null)
        {
            return new Result(Code.GET_ERROR, null, "没有用户");
        }else {
            return new Result(Code.GET_SUCCESS, users, "查询成功");
        }
    }

    /**
     * Description: 添加用户
     */
    @Override
    public Result addUser(User user) {
        try {
            user.setId(IdUtil.getSnowflake(1, 1).nextId());//雪花算法生成ID
            user.setPassword(PasswordUtil.encode(user.getPassword()));//密码加密
            boolean flag = userMapper.addUser(user);
            if (flag)
            {
                return new Result(Code.ADD_SUCCESS, null, "添加成功");
            }else{
                return new Result(Code.ADD_ERROR, null, "添加失败");
            }
        } catch (Exception e){
        return new Result(Code.ADD_ERROR, null, "添加失败");
        }
    }

    /**
     * Description: 修改用户
     */
    @Override
    public Result updateUser(User user) {
        try {
            user.setPassword(PasswordUtil.encode(user.getPassword()));
            boolean flag = userMapper.updateUser(user);
            if (flag)
            {
                return new Result(Code.PUT_SUCCESS, null, "修改成功");
            }else {
                return new Result(Code.PUT_ERROR, null, "修改失败");
            }
        } catch (Exception e) {
            return new Result(Code.PUT_ERROR, null, "修改失败");
        }
    }

    /**
     * Description: 删除用户
     */
    @Override
    public Result deleteUser(String username) {
        boolean flag = userMapper.deleteUser(username);
        if (flag)
        {
            return new Result(Code.DEL_SUCCESS, null, "删除成功");
        }else {
            return new Result(Code.DEL_ERROR, null, "删除失败");
        }
    }

    /**
     * Description: 登录
     */
    @Override
    public Result login(String username, String password) {
        User user = userMapper.getUserByUsername(username);
        if ( user == null ){
            return new Result(Code.USER_NOT_EXIST, null, "用户不存在");
        }else {
            if (PasswordUtil.matches(password, user.getPassword()) &&  user.getUsername().equals(username)){
                //设置token
                JwtUtil jwtUtil = new JwtUtil();
                String token = jwtUtil.generateToken(user);
                Map<String, String> tokenData = new HashMap<>();
                tokenData.put("token", token);
                return new Result(Code.USER_LOGIN, tokenData, "登录成功");
            }else {
                return new Result(Code.USER_LOGIN_ERROR, null, "密码错误");
            }
        }
    }

    /**
     * Description: 注册
     */
    @Override
    public Result register(User user) {
        User user1 = userMapper.getUserByUsername(user.getUsername());
        if ( user1 != null ){
            return new Result(Code.USER_IS_EXIST, null, "用户已存在");
        }else {
            try {
                user.setPassword(PasswordUtil.encode(user.getPassword()));
                boolean flag = userMapper.addUser(user);
                if (flag) {
                    return new Result(Code.ADD_SUCCESS, null, "注册成功");
                }else {
                    return new Result(Code.ADD_ERROR, null, "注册失败");
                }
            } catch (Exception e) {
                return new Result(Code.ADD_ERROR, null, "注册失败");
            }
        }
    }


    @Override
    public Result updatePassword(String username, String oldPassword, String newPassword) {
        User user = userMapper.getUserByUsername(username);
        if ( user == null ){
            return new Result(Code.USER_NOT_EXIST, null, "用户不存在");
        }else {
            if (PasswordUtil.matches(oldPassword, user.getPassword())){
                user.setPassword(PasswordUtil.encode(newPassword));
                boolean flag = userMapper.updateUser(user);
                if (flag){
                    return new Result(Code.PUT_SUCCESS, null, "修改成功");
                }else {
                    return new Result(Code.PUT_ERROR, null, "修改失败");
                }
           }else {
                return new Result(Code.USER_LOGIN_ERROR, null, "密码错误");
            }
        }
    }

}
