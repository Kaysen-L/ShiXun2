package com.lihaohui.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lihaohui.pojo.Members;
import com.lihaohui.service.MembersService;
import com.lihaohui.mapper.MembersMapper;
import org.springframework.stereotype.Service;

/**
* @author Administrator
* @description 针对表【members(社团成员关系表)】的数据库操作Service实现
* @createDate 2026-06-26 16:12:57
*/
@Service
public class MembersServiceImpl extends ServiceImpl<MembersMapper, Members>
    implements MembersService{

}




