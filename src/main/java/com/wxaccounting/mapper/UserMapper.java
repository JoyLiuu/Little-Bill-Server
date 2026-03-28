package com.wxaccounting.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wxaccounting.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
