package com.example.demo.mapper;

import com.example.demo.entity.Category;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface CategoryMapper {

    @Select("SELECT id, name, create_time AS createTime " +
            "FROM t_category ORDER BY id ASC")
    List<Category> findAll();
    @Select("SELECT * FROM t_category WHERE id = #{id}")
    Category findById(@Param("id") Integer id);
}