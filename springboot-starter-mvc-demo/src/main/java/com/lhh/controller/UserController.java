package com.lhh.controller;

import com.lhh.pojo.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @GetMapping("user")
    public User user(){
        return new User("李浩晖", 18, "男", "上海");
    }
}
