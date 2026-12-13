package com.example.demo.service;
import com.example.demo.common.PageResult;
import com.example.demo.common.Result;
import com.example.demo.dto.ProductPublishDTO;
import com.example.demo.dto.ProductUpdateDTO;
import com.example.demo.entity.Product;
import com.example.demo.mapper.CategoryMapper;
import com.example.demo.mapper.ProductMapper;
import org.springframework.stereotype.Service;
import java.util.List;
import com.example.demo.mapper.OrderMapper;
import java.math.BigDecimal;

@Service
public class ProductService {

    private final ProductMapper productMapper;
    private final CategoryMapper categoryMapper;
    private final OrderMapper orderMapper;

    public ProductService(ProductMapper productMapper,
                          CategoryMapper categoryMapper,
                          OrderMapper orderMapper) {
        this.productMapper = productMapper;
        this.categoryMapper = categoryMapper;
        this.orderMapper = orderMapper;
    }

    public Result<Integer> publish(Integer userId,
                                   ProductPublishDTO dto) {

        if (userId == null) {
            return Result.error("请先登录");
        }

        if (dto.name() == null || dto.name().isBlank()) {
            return Result.error("商品名称不能为空");
        }

        if (dto.name().length() > 100) {
            return Result.error("商品名称不能超过100个字符");
        }

        if (dto.price() == null ||
                dto.price().compareTo(BigDecimal.ZERO) <= 0) {
            return Result.error("商品价格必须大于0");
        }

        if (dto.price().compareTo(
                new BigDecimal("99999999.99")) > 0) {
            return Result.error("商品价格过高");
        }

        if (dto.price().stripTrailingZeros().scale() > 2) {
            return Result.error("商品价格最多保留两位小数");
        }

        if (dto.categoryId() == null) {
            return Result.error("请选择商品分类");
        }

        if (categoryMapper.findById(dto.categoryId()) == null) {
            return Result.error("商品分类不存在");
        }

        if (dto.image() != null && dto.image().length() > 255) {
            return Result.error("商品图片地址过长");
        }

        Product product = new Product();

        product.setUserId(userId);
        product.setCategoryId(dto.categoryId());
        product.setName(dto.name().trim());
        product.setDescription(dto.description());
        product.setPrice(dto.price());
        product.setImage(dto.image());

        int rows = productMapper.insertProduct(product);

        if (rows != 1) {
            return Result.error("商品发布失败");
        }

        return Result.success("商品发布成功", product.getId());
    }
    // 修改商品信息
    public Result<Integer> update(Integer userId,
                                  Integer id,
                                  ProductUpdateDTO dto) {

        // 1. 检查登录状态
        if (userId == null) {
            return Result.error("请先登录");
        }

        // 2. 检查商品ID
        if (id == null || id <= 0) {
            return Result.error("商品ID不合法");
        }

        // 3. 检查请求参数
        if (dto == null) {
            return Result.error("商品信息不能为空");
        }

        // 4. 检查商品是否存在
        Product product = productMapper.findById(id);

        if (product == null) {
            return Result.error("商品不存在");
        }

        // 5. 商品所有权校验
        if (!userId.equals(product.getUserId())) {
            return Result.error("无权修改该商品");
        }
        // 禁止修改已关联订单的商品
        if (orderMapper.countByProductId(id) > 0) {
            return Result.error("商品已关联订单，不允许修改");
        }

        // 6. 检查商品名称
        if (dto.name() == null || dto.name().isBlank()) {
            return Result.error("商品名称不能为空");
        }

        if (dto.name().trim().length() > 100) {
            return Result.error("商品名称不能超过100个字符");
        }

        // 7. 检查商品价格
        if (dto.price() == null ||
                dto.price().compareTo(BigDecimal.ZERO) <= 0) {
            return Result.error("商品价格必须大于0");
        }

        if (dto.price().compareTo(
                new BigDecimal("99999999.99")) > 0) {
            return Result.error("商品价格过高");
        }

        if (dto.price().stripTrailingZeros().scale() > 2) {
            return Result.error("商品价格最多保留两位小数");
        }

        // 8. 检查商品分类
        if (dto.categoryId() == null) {
            return Result.error("请选择商品分类");
        }

        if (categoryMapper.findById(dto.categoryId()) == null) {
            return Result.error("商品分类不存在");
        }

        // 9. 检查图片地址
        if (dto.image() != null && dto.image().length() > 255) {
            return Result.error("商品图片地址过长");
        }

        // 10. 更新数据库
        int rows = productMapper.updateProduct(
                id,
                userId,
                dto.categoryId(),
                dto.name().trim(),
                dto.description(),
                dto.price(),
                dto.image()
        );

        if (rows != 1) {
            return Result.error("商品修改失败");
        }

        return Result.success("商品修改成功", id);
    }
    public Result<List<Product>> list() {

        List<Product> products = productMapper.findAll();

        return Result.success("获取商品列表成功", products);
    }
    public Result<Product> detail(Integer id) {

        if (id == null || id <= 0) {
            return Result.error("商品ID不合法");
        }

        Product product = productMapper.findById(id);

        if (product == null) {
            return Result.error("商品不存在");
        }

        return Result.success("获取商品详情成功", product);
    }
    public Result<PageResult<Product>> searchProducts(
            String keyword,
            Integer categoryId,
            Integer page,
            Integer pageSize) {

        if (page == null || page < 1) {
            return Result.error("页码不能小于1");
        }

        if (pageSize == null || pageSize < 1 || pageSize > 100) {
            return Result.error("每页数量必须在1到100之间");
        }

        if (categoryId != null && categoryId < 1) {
            return Result.error("商品分类ID不合法");
        }

        if (keyword != null) {
            keyword = keyword.trim();

            if (keyword.length() > 100) {
                return Result.error("搜索关键词过长");
            }
        }

        long offset = (page - 1L) * pageSize;

        Long total = productMapper.countProducts(
                keyword, categoryId
        );

        List<Product> records = productMapper.searchProducts(
                keyword, categoryId, offset, pageSize
        );

        PageResult<Product> pageResult = new PageResult<>(
                total,
                page,
                pageSize,
                records
        );

        return Result.success("商品查询成功", pageResult);
    }
    // 修改商品上架状态
    // 修改商品上架状态
    public Result<Integer> updateStatus(
            Integer userId,
            Integer id,
            Integer status) {

        if (userId == null) {
            return Result.error("请先登录");
        }

        if (id == null || id <= 0) {
            return Result.error("商品ID不合法");
        }

        if (status == null || (status != 0 && status != 1)) {
            return Result.error("商品状态不合法");
        }

        Product product = productMapper.findById(id);

        if (product == null) {
            return Result.error("商品不存在");
        }

        if (!userId.equals(product.getUserId())) {
            return Result.error("无权操作该商品");
        }

        // 检查商品是否关联订单
        if (orderMapper.countByProductId(id) > 0) {
            return Result.error("商品已关联订单，不允许修改上架状态");
        }

        int rows = productMapper.updateProductStatus(
                id, userId, status
        );

        if (rows != 1) {
            return Result.error("商品状态修改失败");
        }

        return Result.success("商品状态修改成功", rows);
    }
    // 删除商品
    // 删除商品
    public Result<Integer> deleteProduct(
            Integer userId,
            Integer id) {

        if (userId == null) {
            return Result.error("请先登录");
        }

        if (id == null || id <= 0) {
            return Result.error("商品ID不合法");
        }

        Product product = productMapper.findById(id);

        if (product == null) {
            return Result.error("商品不存在");
        }

        if (!userId.equals(product.getUserId())) {
            return Result.error("无权删除该商品");
        }

        // 禁止删除已关联订单的商品
        if (orderMapper.countByProductId(id) > 0) {
            return Result.error("商品已关联订单，不允许删除");
        }

        int rows = productMapper.deleteProduct(id, userId);

        if (rows != 1) {
            return Result.error("商品删除失败");
        }

        return Result.success("商品删除成功", rows);
    }
}