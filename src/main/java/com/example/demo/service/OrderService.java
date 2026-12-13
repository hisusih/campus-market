package com.example.demo.service;

import com.example.demo.common.Result;
import com.example.demo.entity.Order;
import com.example.demo.entity.Product;
import com.example.demo.mapper.OrderMapper;
import com.example.demo.mapper.ProductMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    private final OrderMapper orderMapper;
    private final ProductMapper productMapper;

    public OrderService(OrderMapper orderMapper,
                        ProductMapper productMapper) {
        this.orderMapper = orderMapper;
        this.productMapper = productMapper;
    }

    // 创建订单
    // 创建订单
    @Transactional(rollbackFor = Exception.class)
    public Result<Long> createOrder(Integer buyerId, Integer productId) {

        if (buyerId == null) {
            return Result.error("请先登录");
        }

        if (productId == null || productId <= 0) {
            return Result.error("商品ID不合法");
        }

        // 查询商品
        Product product = productMapper.findById(productId);

        if (product == null) {
            return Result.error("商品不存在");
        }

        // 禁止购买自己的商品
        if (buyerId.equals(product.getUserId())) {
            return Result.error("不能购买自己发布的商品");
        }

        // 检查商品状态
        if (product.getStatus() == null ||
                product.getStatus() != 0) {
            return Result.error("商品已下架或已售出");
        }

        // 优先抢占商品，防止重复购买
        int updateRows = productMapper.markProductSold(productId);

        if (updateRows != 1) {
            return Result.error("商品已不可购买，请刷新商品列表");
        }

        // 创建订单对象
        Order order = new Order();

        order.setOrderNo("ORD" +
                UUID.randomUUID().toString().replace("-", ""));

        order.setBuyerId(buyerId);
        order.setSellerId(product.getUserId());
        order.setProductId(productId);
        order.setAmount(product.getPrice());
        order.setStatus(0);

        // 保存订单
        int rows = orderMapper.insertOrder(order);

        if (rows != 1) {

            // 订单创建失败，回滚商品状态
            TransactionAspectSupport.currentTransactionStatus()
                    .setRollbackOnly();

            return Result.error("订单创建失败");
        }

        return Result.success("订单创建成功", order.getId());
    }
    // 查询买家的订单
    public Result<List<Order>> buyerOrders(Integer userId) {

        if (userId == null) {
            return Result.error("请先登录");
        }

        List<Order> orders = orderMapper.findByBuyerId(userId);

        return Result.success("查询订单成功", orders);
    }

    // 查询卖家的订单
    public Result<List<Order>> sellerOrders(Integer userId) {

        if (userId == null) {
            return Result.error("请先登录");
        }

        List<Order> orders = orderMapper.findBySellerId(userId);

        return Result.success("查询订单成功", orders);
    }
    // 卖家确认订单
    @Transactional(rollbackFor = Exception.class)
    public Result<Integer> confirmOrder(
            Integer sellerId,
            Long orderId) {

        if (sellerId == null) {
            return Result.error("请先登录");
        }

        if (orderId == null || orderId <= 0) {
            return Result.error("订单ID不合法");
        }

        int rows = orderMapper.updateStatus(
                orderId,
                sellerId,
                1
        );

        if (rows != 1) {
            return Result.error("订单不存在、无权操作或订单已处理");
        }

        return Result.success("订单确认成功", rows);
    }
}