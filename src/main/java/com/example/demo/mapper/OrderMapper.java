package com.example.demo.mapper;

import com.example.demo.entity.Order;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderMapper {

    // 创建订单
    @Insert("""
        INSERT INTO t_order
        (order_no, buyer_id, seller_id, product_id, amount, status)
        VALUES
        (#{orderNo}, #{buyerId}, #{sellerId},
         #{productId}, #{amount}, #{status})
        """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertOrder(Order order);

    // 根据订单ID查询订单
    @Select("SELECT * FROM t_order WHERE id = #{id}")
    @Results({
            @Result(property = "orderNo", column = "order_no"),
            @Result(property = "buyerId", column = "buyer_id"),
            @Result(property = "sellerId", column = "seller_id"),
            @Result(property = "productId", column = "product_id"),
            @Result(property = "createTime", column = "create_time"),
            @Result(property = "updateTime", column = "update_time")
    })
    Order findById(@Param("id") Long id);

    // 根据订单编号查询
    @Select("SELECT * FROM t_order WHERE order_no = #{orderNo}")
    Order findByOrderNo(@Param("orderNo") String orderNo);

    // 查询买家的订单
    @Select("""
        SELECT * FROM t_order
        WHERE buyer_id = #{userId}
        ORDER BY create_time DESC
        """)
    List<Order> findByBuyerId(@Param("userId") Integer userId);

    // 查询卖家的订单
    @Select("""
        SELECT * FROM t_order
        WHERE seller_id = #{userId}
        ORDER BY create_time DESC
        """)
    List<Order> findBySellerId(@Param("userId") Integer userId);

    // 修改订单状态
    @Update("""
    UPDATE t_order
    SET status = #{status}
    WHERE id = #{id}
      AND seller_id = #{sellerId}
      AND status = 0
    """)
    int updateStatus(
            @Param("id") Long id,
            @Param("sellerId") Integer sellerId,
            @Param("status") Integer status
    );
    // 查询商品是否已经产生订单
    @Select("""
    SELECT COUNT(*)
    FROM t_order
    WHERE product_id = #{productId}
    """)
    int countByProductId(@Param("productId") Integer productId);
}