package com.example.server9;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.server9.mapper") // 扫描Mapper接口
public class Server9Application {
    public static void main(String[] args) {
        SpringApplication.run(Server9Application.class, args);
    }
}