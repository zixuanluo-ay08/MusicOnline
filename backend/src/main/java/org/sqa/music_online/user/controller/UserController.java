package org.sqa.music_online.user.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.sqa.music_online.common.ResponseData;
import org.sqa.music_online.user.entity.User;
import org.sqa.music_online.user.service.UserService;

@Controller
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/login")
    @ResponseBody
    public ResponseData login(String userName, String password) {
        String token = userService.login(userName, password);
        if (token != null) {
            return ResponseData.success(token);
        } else {
            return ResponseData.error(201, "用户不存在或用户名和密码错误！");
        }
    }

    @PostMapping("/register")
    @ResponseBody
    public ResponseData register(User user) {
        boolean flag = userService.register(user);
        if (flag) {
            return ResponseData.success();
        } else {
            return ResponseData.error(202, "注册失败，该用户可能存在！");
        }
    }

    @PostMapping("/checkUser")
    @ResponseBody
    public ResponseData checkUser() {
        User user = userService.checkUser();
        if (user == null) {
            return ResponseData.error(203, "用户未登录");
        } else {
            return ResponseData.success(user);
        }
    }

}
