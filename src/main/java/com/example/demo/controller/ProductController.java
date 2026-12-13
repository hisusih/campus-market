package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.dto.ProductPublishDTO;
import com.example.demo.dto.ProductStatusDTO;
import com.example.demo.dto.ProductUpdateDTO;
import com.example.demo.service.ProductService;
import org.springframework.web.bind.annotation.*;
import com.example.demo.entity.Product;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.demo.common.PageResult;
import com.example.demo.entity.Product;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/publish")
    public Result<Integer> publish(
            @RequestAttribute("userId") Integer userId,
            @RequestBody ProductPublishDTO dto) {

        return productService.publish(userId, dto);
    }
    // 修改商品信息
    @PutMapping("/update/{id}")
    public Result<Integer> update(
            @RequestAttribute("userId") Integer userId,
            @PathVariable("id") Integer id,
            @RequestBody ProductUpdateDTO dto) {

        return productService.update(userId, id, dto);
    }
    @GetMapping("/list")
    public Result<List<Product>> list() {
        return productService.list();
    }
    @GetMapping("/detail/{id}")
    public Result<Product> detail(@PathVariable("id") Integer id) {
        return productService.detail(id);
    }
    @GetMapping("/search")
    public Result<PageResult<Product>> searchProducts(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer categoryId,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize) {

        return productService.searchProducts(
                keyword,
                categoryId,
                page,
                pageSize
        );
    }
    // 商品上架与下架
    @PutMapping("/status/{id}")
    public Result<Integer> updateStatus(
            @RequestAttribute("userId") Integer userId,
            @PathVariable("id") Integer id,
            @RequestBody ProductStatusDTO dto) {

        return productService.updateStatus(
                userId, id, dto.status()
        );
    }
    // 删除商品
    @DeleteMapping("/delete/{id}")
    public Result<Integer> deleteProduct(
            @RequestAttribute("userId") Integer userId,
            @PathVariable("id") Integer id) {

        return productService.deleteProduct(userId, id);
    }
}