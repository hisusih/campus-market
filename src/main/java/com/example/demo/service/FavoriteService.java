package com.example.demo.service;

import com.example.demo.common.Result;
import com.example.demo.entity.Favorite;
import com.example.demo.entity.Product;
import com.example.demo.mapper.FavoriteMapper;
import com.example.demo.mapper.ProductMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FavoriteService {

    private final FavoriteMapper favoriteMapper;
    private final ProductMapper productMapper;

    public FavoriteService(
            FavoriteMapper favoriteMapper,
            ProductMapper productMapper) {
        this.favoriteMapper = favoriteMapper;
        this.productMapper = productMapper;
    }

    // 添加收藏
    public Result<Integer> addFavorite(
            Integer userId,
            Integer productId) {

        if (userId == null) {
            return Result.error("请先登录");
        }

        if (productId == null || productId <= 0) {
            return Result.error("商品ID不合法");
        }

        Product product = productMapper.findById(productId);

        if (product == null) {
            return Result.error("商品不存在");
        }

        int rows = favoriteMapper.addFavorite(
                userId, productId
        );

        if (rows == 0) {
            return Result.error("该商品已经收藏");
        }

        return Result.success("收藏成功", rows);
    }

    // 取消收藏
    public Result<Integer> deleteFavorite(
            Integer userId,
            Integer productId) {

        if (userId == null) {
            return Result.error("请先登录");
        }

        if (productId == null || productId <= 0) {
            return Result.error("商品ID不合法");
        }

        int rows = favoriteMapper.deleteFavorite(
                userId, productId
        );

        if (rows == 0) {
            return Result.error("该商品尚未收藏");
        }

        return Result.success("取消收藏成功", rows);
    }

    // 查询我的收藏
    public Result<List<Favorite>> listFavorites(
            Integer userId) {

        if (userId == null) {
            return Result.error("请先登录");
        }

        List<Favorite> favorites =
                favoriteMapper.findByUserId(userId);

        return Result.success("获取收藏列表成功", favorites);
    }

    // 检查商品是否已收藏
    public Result<Boolean> isFavorite(
            Integer userId,
            Integer productId) {

        if (userId == null) {
            return Result.error("请先登录");
        }

        if (productId == null || productId <= 0) {
            return Result.error("商品ID不合法");
        }

        int count = favoriteMapper.countFavorite(
                userId, productId
        );

        return Result.success(
                "查询成功", count > 0
        );
    }
}