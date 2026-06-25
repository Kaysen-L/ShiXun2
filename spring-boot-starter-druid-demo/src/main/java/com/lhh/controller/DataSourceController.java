package com.lhh.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@RestController
public class DataSourceController {
    @Autowired
    private DataSource dataSource;

    @GetMapping("dataSource")
    public Map<String,Object> getDataSource(){
        Map<String,Object> map = new HashMap<>();
        map.put("DataSourceType",dataSource.getClass().getName());
        return map;
    }
}
