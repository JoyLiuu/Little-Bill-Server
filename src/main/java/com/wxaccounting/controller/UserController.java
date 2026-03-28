package com.wxaccounting.controller;

import com.wxaccounting.common.Result;
import com.wxaccounting.entity.User;
import com.wxaccounting.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result<User> login(@RequestParam String openId,
                              @RequestParam(required = false) String avatarUrl,
                              @RequestParam(required = false) String nickName) {
        User user = userService.getOrCreateUser(openId, avatarUrl, nickName);
        return Result.success(user);
    }

    @GetMapping("/info")
    public Result<User> getUserInfo(@RequestParam String openId) {
        User user = userService.getByOpenId(openId);
        if (user == null) {
            return Result.error("用户不存在");
        }
        return Result.success(user);
    }

    @PutMapping("/info")
    public Result<User> updateUserInfo(@RequestParam String openId,
                                       @RequestParam(required = false) String avatarUrl,
                                       @RequestParam(required = false) String nickName) {
        User user = userService.getByOpenId(openId);
        if (user == null) {
            return Result.error("用户不存在");
        }
        if (avatarUrl != null) {
            user.setAvatarUrl(avatarUrl);
        }
        if (nickName != null) {
            user.setNickName(nickName);
        }
        userService.updateById(user);
        return Result.success(user);
    }
}
