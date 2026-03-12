package com.springboot_book.demo.controller;

import com.springboot_book.demo.domain.Result;
import com.springboot_book.demo.domain.User;
import com.springboot_book.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user")
//@CrossOrigin
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result login(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String password = request.get("password");
        return userService.login(username, password);
    }
    @GetMapping("/getAllUser")
    public Result getAllUser() {
        return userService.getAllUser();
    }

    @GetMapping("/getUserByUsername/{username}")
    public Result getUserByUsername(@PathVariable("username") String username) {
        return userService.getUserByUsername(username);
    }

    @GetMapping("/getUserByPhone/{phone}")
    public Result getUserByPhone(@PathVariable("phone") String phone) {
        return userService.getUserByPhone(phone);
    }
    @GetMapping("/getUserByEmail/{email}")
    public Result getUserByEmail(@PathVariable("email") String email) {
        return userService.getUserByEmail(email);
    }
    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        return userService.register(user);
    }
    @PutMapping("/updatePassword")
    public Result updatePassword(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String oldPassword = request.get("oldPassword");
        String newPassword = request.get("newPassword");
        return userService.updatePassword(username, oldPassword, newPassword);
    }

    @PutMapping("/updateUser")
    public Result updateUser(@RequestBody User user) {
        return userService.updateUser(user);
    }
    @DeleteMapping("/deleteUser/{username}")
    public Result deleteUser(@PathVariable("username") String username) {
        return userService.deleteUser(username);
    }
    @PostMapping("/addUser")
    public Result addUser(@RequestBody User user) {
        return userService.addUser(user);
    }
}
