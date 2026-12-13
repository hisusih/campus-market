package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.Favorite;
import com.example.demo.service.FavoriteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/favorite")
public class FavoriteController {

    private final FavoriteService favoriteService;

    public FavoriteController(FavoriteService favoriteService) {
        this.favoriteService = favoriteService;
    }

    // 添加收藏
    @PostMapping("/add")
    public Result<Integer> addFavorite(
            @RequestAttribute("userId") Integer userId,
            @RequestParam Integer productId) {

        return favoriteService.addFavorite(userId, productId);
    }

    // 取消收藏
    @DeleteMapping("/delete/{productId}")
    public Result<Integer> deleteFavorite(
            @RequestAttribute("userId") Integer userId,
            @PathVariable Integer productId) {

        return favoriteService.deleteFavorite(userId, productId);
    }

    // 查询我的收藏
    @GetMapping("/list")
    public Result<List<Favorite>> listFavorites(
            @RequestAttribute("userId") Integer userId) {

        return favoriteService.listFavorites(userId);
    }

    // 检查是否收藏
    @GetMapping("/check/{productId}")
    public Result<Boolean> isFavorite(
            @RequestAttribute("userId") Integer userId,
            @PathVariable Integer productId) {

        return favoriteService.isFavorite(userId, productId);
    }
}