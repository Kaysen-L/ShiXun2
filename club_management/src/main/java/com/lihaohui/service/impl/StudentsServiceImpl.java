package com.lihaohui.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lihaohui.pojo.Students;
import com.lihaohui.service.StudentsService;
import com.lihaohui.mapper.StudentsMapper;
import org.springframework.stereotype.Service;

/**
* @author Administrator
* @description 针对表【students(学生基本信息表)】的数据库操作Service实现
* @createDate 2026-06-26 16:12:57
*/
@Service
public class StudentsServiceImpl extends ServiceImpl<StudentsMapper, Students>
    implements StudentsService{

}




