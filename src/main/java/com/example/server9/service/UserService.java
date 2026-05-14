package com.example.server9.service;

import com.example.server9.common.Result;
import com.example.server9.entity.User;

public interface UserService {
    Result<String> login(User user);
}