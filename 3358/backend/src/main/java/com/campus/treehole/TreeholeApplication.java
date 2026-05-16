package com.campus.treehole;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 校园树洞后端服务启动类
 * 技术栈：Spring Boot 3.x + MyBatis Plus + MySQL
 */
@SpringBootApplication
@MapperScan("com.campus.treehole.mapper")
public class TreeholeApplication {

    public static void main(String[] args) {
        SpringApplication.run(TreeholeApplication.class, args);
    }
}
