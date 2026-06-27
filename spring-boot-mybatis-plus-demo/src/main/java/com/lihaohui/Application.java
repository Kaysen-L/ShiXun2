package com.lihaohui;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @Author 李浩晖
 * @Classname
 * @Description TODO
 * @Date 2026/6/26 15:32
 */
@SpringBootApplication
@MapperScan("com.lihaohui.mapper")
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

}
