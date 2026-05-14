package com.example.server9.controller;

import com.example.server9.common.Result;
import com.example.server9.entity.User;
import com.example.server9.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // 登录接口（放行）
    @PostMapping("/login")
    public Result<String> login(@RequestBody User user) {
        return userService.login(user);
    }

    // 受保护的测试接口
    @PostMapping("/test")
    public Result<String> testAuth() {
        return Result.success("Server9：JWT鉴权通过，访问受保护接口成功");
    }
}