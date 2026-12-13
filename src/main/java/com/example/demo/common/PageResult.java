package com.example.demo.common;

import java.util.List;

public record PageResult<T>(
        Long total,
        Integer page,
        Integer pageSize,
        List<T> records
) {
}