package com.lhh.mapper;

import com.lhh.pojo.Dept;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


public interface DeptMapper {
    List<Dept> findAll();
}
