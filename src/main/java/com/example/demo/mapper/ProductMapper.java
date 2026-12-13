package com.example.demo.mapper;

import com.example.demo.entity.Product;
import org.apache.ibatis.annotations.*;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface ProductMapper {

    // 发布商品
    @Insert("""
        INSERT INTO t_product
        (user_id, category_id, name, description, price, image)
        VALUES
        (#{userId}, #{categoryId}, #{name},
         #{description}, #{price}, #{image})
        """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertProduct(Product product);

    // 根据ID查询商品
    @Select("SELECT * FROM t_product WHERE id = #{id}")
    Product findById(@Param("id") Integer id);

    // 查询所有商品
    @Select("""
        SELECT * FROM t_product
        ORDER BY create_time DESC, id DESC
        """)
    List<Product> findAll();

    // 商品搜索与分页查询
    @Select("""
        <script>
        SELECT * FROM t_product
        WHERE status = 0
        <if test="keyword != null and keyword != ''">
            AND name LIKE CONCAT('%', #{keyword}, '%')
        </if>
        <if test="categoryId != null">
            AND category_id = #{categoryId}
        </if>
        ORDER BY create_time DESC, id DESC
        LIMIT #{offset}, #{pageSize}
        </script>
        """)
    List<Product> searchProducts(
            @Param("keyword") String keyword,
            @Param("categoryId") Integer categoryId,
            @Param("offset") Long offset,
            @Param("pageSize") Integer pageSize
    );

    // 统计符合条件的商品数量
    @Select("""
        <script>
        SELECT COUNT(*) FROM t_product
        WHERE status = 0
        <if test="keyword != null and keyword != ''">
            AND name LIKE CONCAT('%', #{keyword}, '%')
        </if>
        <if test="categoryId != null">
            AND category_id = #{categoryId}
        </if>
        </script>
        """)
    Long countProducts(
            @Param("keyword") String keyword,
            @Param("categoryId") Integer categoryId
    );

    // 修改商品信息，禁止修改已关联订单的商品
    @Update("""
        UPDATE t_product
        SET category_id = #{categoryId},
            name = #{name},
            description = #{description},
            price = #{price},
            image = #{image}
        WHERE id = #{id}
          AND user_id = #{userId}
          AND NOT EXISTS (
              SELECT 1
              FROM t_order
              WHERE product_id = #{id}
          )
        """)
    int updateProduct(
            @Param("id") Integer id,
            @Param("userId") Integer userId,
            @Param("categoryId") Integer categoryId,
            @Param("name") String name,
            @Param("description") String description,
            @Param("price") BigDecimal price,
            @Param("image") String image
    );

    // 修改商品状态，禁止已售商品重新上架
    @Update("""
        UPDATE t_product
        SET status = #{status}
        WHERE id = #{id}
          AND user_id = #{userId}
          AND NOT EXISTS (
              SELECT 1
              FROM t_order
              WHERE product_id = #{id}
          )
        """)
    int updateProductStatus(
            @Param("id") Integer id,
            @Param("userId") Integer userId,
            @Param("status") Integer status
    );

    // 删除商品，禁止删除已关联订单的商品
    @Delete("""
        DELETE FROM t_product
        WHERE id = #{id}
          AND user_id = #{userId}
          AND NOT EXISTS (
              SELECT 1
              FROM t_order
              WHERE product_id = #{id}
          )
        """)
    int deleteProduct(
            @Param("id") Integer id,
            @Param("userId") Integer userId
    );

    // 商品购买成功后更新商品状态
    @Update("""
        UPDATE t_product
        SET status = 1
        WHERE id = #{id}
          AND status = 0
        """)
    int markProductSold(@Param("id") Integer id);
}