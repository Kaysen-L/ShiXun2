package com.lhh.mapper;

import com.lhh.pojo.Dept;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class DeptMapperTest {
    @Autowired
    private DeptMapper deptMapper;

    @Test
    public void test01(){
        List<Dept> depts = deptMapper.findAll();
        depts.forEach(dept -> System.out.println(dept));
        depts.forEach(System.out::println);
    }
}
