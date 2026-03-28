package com.wxaccounting.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wxaccounting.entity.User;
import com.wxaccounting.mapper.UserMapper;
import com.wxaccounting.service.UserService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public User getOrCreateUser(String openId, String avatarUrl, String nickName) {
        User user = getByOpenId(openId);
        if (user == null) {
            user = new User();
            user.setOpenId(openId);
            user.setAvatarUrl(avatarUrl);
            user.setNickName(nickName);
            user.setRegisterTime(LocalDateTime.now());
            user.setCreateTime(LocalDateTime.now());
            user.setUpdateTime(LocalDateTime.now());
            user.setDeleted(0);
            save(user);
        }
        return user;
    }

    @Override
    public User getByOpenId(String openId) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getOpenId, openId).eq(User::getDeleted, 0);
        return getOne(wrapper);
    }
}
