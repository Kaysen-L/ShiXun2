package com.lhh.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@RequestMapping("/hello")
public class HelloController {
    @GetMapping("hello")
    public String hello(){
        return "hello world";
    }

}
