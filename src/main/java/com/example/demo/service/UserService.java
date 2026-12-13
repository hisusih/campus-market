package com.example.demo.service;

import com.example.demo.common.Result;
import com.example.demo.dto.LoginDTO;
import com.example.demo.dto.RegisterDTO;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.util.JwtUtil;
import com.example.demo.vo.LoginVO;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.nio.charset.StandardCharsets;

@Service
public class UserService {

    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserService(UserMapper userMapper,
                       PasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil) {
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public Result<Void> register(RegisterDTO dto) {

        if (dto.username() == null || dto.username().isBlank()) {
            return Result.error("用户名不能为空");
        }

        if (dto.username().length() > 50) {
            return Result.error("用户名过长");
        }

        if (dto.password() == null || dto.password().length() < 6) {
            return Result.error("密码长度不能少于6位");
        }

        if (dto.password().getBytes(StandardCharsets.UTF_8).length > 72) {
            return Result.error("密码过长");
        }

        if (dto.nickname() != null && dto.nickname().length() > 50) {
            return Result.error("昵称过长");
        }

        if (userMapper.findByUsername(dto.username()) != null) {
            return Result.error("用户名已存在");
        }

        User user = new User();
        user.setUsername(dto.username());
        user.setPassword(passwordEncoder.encode(dto.password()));
        user.setNickname(dto.nickname());

        try {
            userMapper.insertUser(user);
        } catch (DuplicateKeyException e) {
            return Result.error("用户名已存在");
        }

        return Result.success("注册成功", null);
    }

    public Result<LoginVO> login(LoginDTO dto) {

        if (dto.username() == null || dto.username().isBlank()
                || dto.password() == null
                || dto.password().isBlank()) {
            return Result.error("用户名和密码不能为空");
        }

        if (dto.password().getBytes(StandardCharsets.UTF_8).length > 72) {
            return Result.error("用户名或密码错误");
        }

        User user = userMapper.findByUsername(dto.username());

        if (user == null ||
                !passwordEncoder.matches(dto.password(), user.getPassword())) {
            return Result.error("用户名或密码错误");
        }

        if (user.getStatus() == null || user.getStatus() != 1) {
            return Result.error("该账号已被禁用");
        }

        String token = jwtUtil.generateToken(user.getId());

        user.setPassword(null);

        LoginVO loginVO = new LoginVO(token, user);

        return Result.success("登录成功", loginVO);
    }
    public Result<User> getUserInfo(Integer userId) {

        User user = userMapper.findById(userId);

        if (user == null) {
            return Result.error("用户不存在");
        }

        if (user.getStatus() == null || user.getStatus() != 1) {
            return Result.error("该账号已被禁用");
        }

        return Result.success("获取用户信息成功", user);
    }

}