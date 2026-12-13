package com.example.demo.service;

import com.example.demo.common.Result;
import com.example.demo.entity.Category;
import com.example.demo.mapper.CategoryMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryMapper categoryMapper;

    public CategoryService(CategoryMapper categoryMapper) {
        this.categoryMapper = categoryMapper;
    }

    public Result<List<Category>> findAll() {
        List<Category> categories = categoryMapper.findAll();

        return Result.success("获取商品分类成功", categories);
    }
}