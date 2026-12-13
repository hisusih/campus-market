package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.dto.LoginDTO;
import com.example.demo.dto.RegisterDTO;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import com.example.demo.vo.LoginVO;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 用户注册
    @PostMapping("/register")
    public Result<Void> register(@RequestBody RegisterDTO dto) {
        return userService.register(dto);
    }

    // 用户登录
    @PostMapping("/login")
    public Result<LoginVO> login(@RequestBody LoginDTO dto) {
        return userService.login(dto);
    }

    // 获取当前用户信息
    @GetMapping("/info")
    public Result<User> getUserInfo(
            @RequestAttribute("userId") Integer userId) {

        return userService.getUserInfo(userId);
    }
}