package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.Order;
import com.example.demo.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // 创建订单
    @PostMapping("/create")
    public Result<Long> createOrder(
            @RequestAttribute("userId") Integer userId,
            @RequestParam Integer productId) {

        return orderService.createOrder(userId, productId);
    }

    // 查询我买到的订单
    @GetMapping("/buyer")
    public Result<List<Order>> buyerOrders(
            @RequestAttribute("userId") Integer userId) {

        return orderService.buyerOrders(userId);
    }

    // 查询我卖出的订单
    @GetMapping("/seller")
    public Result<List<Order>> sellerOrders(
            @RequestAttribute("userId") Integer userId) {

        return orderService.sellerOrders(userId);
    }
    // 卖家确认订单
    @PutMapping("/{id}/confirm")
    public Result<Integer> confirmOrder(
            @RequestAttribute("userId") Integer userId,
            @PathVariable("id") Long id) {

        return orderService.confirmOrder(userId, id);
    }
}