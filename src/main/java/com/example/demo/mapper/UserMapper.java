package com.example.demo.mapper;

import com.example.demo.entity.User;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface UserMapper {

    // 查询所有用户
    @Select("SELECT id, username FROM t_user")
    List<User> findAll();

    // 根据用户名查询用户
    @Select("SELECT * FROM t_user WHERE username = #{username}")
    User findByUsername(String username);

    // 新增用户
    @Insert("INSERT INTO t_user(username, password, nickname) " +
            "VALUES(#{username}, #{password}, #{nickname})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertUser(User user);

    // 根据用户ID查询用户信息
    @Select("SELECT id, username, nickname, phone, avatar, " +
            "role, status, create_time AS createTime " +
            "FROM t_user WHERE id = #{id}")
    User findById(@Param("id") Integer id);
}