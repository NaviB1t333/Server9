package com.example.server9.mapper;

import com.example.server9.entity.User;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

@Repository
public interface UserMapper {
    @Select("SELECT id, username, password FROM user WHERE username = #{username}")
    User findByUsername(String username);
}