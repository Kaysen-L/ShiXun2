package com.lihaohui;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @Author 李浩晖
 * @Classname
 * @Description TODO
 * @Date 2026/6/25 15:11
 */
@SpringBootApplication
@MapperScan("com.lihaohui.mapper")
public class MainApplication {
    public static void main(String[] args) {
        SpringApplication.run(MainApplication.class, args);
    }
}
