package com.example.demo.vo;

import com.example.demo.entity.User;

public record LoginVO(
        String token,
        User user
) {
}