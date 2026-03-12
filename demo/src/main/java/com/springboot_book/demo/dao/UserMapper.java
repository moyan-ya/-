package com.springboot_book.demo.dao;

import com.springboot_book.demo.domain.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {

    /**
     *  增加用户
     */
    @Insert("insert into user(id,username,password,email,phone) values(#{id},#{username},#{password},#{email},#{phone})")
    boolean addUser(User user);


    //分页查询用户
//    @Select("select * from user limit #{start},#{size}")
//    List<User> getUserByPage(@Param("start") int start, @Param("size") int size);




    /**
     *  通过用户名查询用户信息
     */
    @Select("select * from user where username=#{username}")
    User getUserByUsername(String username);

    /**
     *  通过手机号查询用户
     */
    @Select("select * from user where phone=#{phone}")
    User getUserByPhone(String phone);

    /**
     *  通过邮箱查询用户
     */
    @Select("select * from user where email=#{email}")
    User getUserByEmail(String email);

    /**
     *  查询所有用户信息
     */
    @Select("select * from user")
    List<User> getAllUser();

    /**
     *  修改用户信息
     */
    @Update("update user set password=#{password},email=#{email},phone=#{phone} where username=#{username}")
    boolean updateUser(User user);

    /**
     *  删除用户
     */
    @Delete("delete from user where username= #{username}")
    boolean deleteUser(String username);


}
