package com.example.demo.mapper;

import com.example.demo.entity.Favorite;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface FavoriteMapper {

    // 添加收藏，防止重复收藏
    @Insert("""
        INSERT IGNORE INTO t_favorite
        (user_id, product_id)
        VALUES
        (#{userId}, #{productId})
        """)
    int addFavorite(
            @Param("userId") Integer userId,
            @Param("productId") Integer productId
    );

    // 取消收藏
    @Delete("""
        DELETE FROM t_favorite
        WHERE user_id = #{userId}
          AND product_id = #{productId}
        """)
    int deleteFavorite(
            @Param("userId") Integer userId,
            @Param("productId") Integer productId
    );

    // 查询用户收藏列表
    @Select("""
        SELECT
            id,
            user_id AS userId,
            product_id AS productId,
            create_time AS createTime
        FROM t_favorite
        WHERE user_id = #{userId}
        ORDER BY create_time DESC
        """)
    List<Favorite> findByUserId(
            @Param("userId") Integer userId
    );

    // 查询商品是否已经收藏
    @Select("""
        SELECT COUNT(*)
        FROM t_favorite
        WHERE user_id = #{userId}
          AND product_id = #{productId}
        """)
    int countFavorite(
            @Param("userId") Integer userId,
            @Param("productId") Integer productId
    );
}