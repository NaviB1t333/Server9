package com.example.server9.service.impl;

import com.example.server9.common.Result;
import com.example.server9.entity.User;
import com.example.server9.mapper.UserMapper;
import com.example.server9.security.JwtUtil;
import com.example.server9.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public Result<String> login(User user) {
        // 1. 根据用户名查询用户
        User dbUser = userMapper.findByUsername(user.getUsername());
        if (dbUser == null) {
            return Result.error("用户名不存在");
        }

        // 2. 校验密码（测试用明文对比，正式环境请用 BCryptPasswordEncoder 加密）
        if (!user.getPassword().equals(dbUser.getPassword())) {
            return Result.error("密码错误");
        }

        // 3. 生成 JWT 并返回
        String token = jwtUtil.generateToken(dbUser.getUsername());
        return Result.success(token);
    }
}