package com.lhh.controller;

import com.lhh.pojo.Dept;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DeptController {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping("dept/getDept")
    public List<Dept> getDept(){
        return jdbcTemplate.query("select * from dept", new BeanPropertyRowMapper<>(Dept.class));
    }
}
