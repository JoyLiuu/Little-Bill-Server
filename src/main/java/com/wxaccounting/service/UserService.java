package com.wxaccounting.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wxaccounting.entity.User;

public interface UserService extends IService<User> {
    User getOrCreateUser(String openId, String avatarUrl, String nickName);
    User getByOpenId(String openId);
}
