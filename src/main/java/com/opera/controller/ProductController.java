package com.opera.controller;

import com.opera.common.Result;
import com.opera.entity.Product;
import com.opera.entity.User;
import com.opera.mapper.RedemptionRecordMapper;
import com.opera.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 商品Controller
 */
@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private RedemptionRecordMapper redemptionRecordMapper;

    /**
     * 查询所有商品
     */
    @GetMapping("/list")
    public Result<List<Product>> getAllProducts(@RequestParam(required = false) String productType) {
        List<Product> products;
        if (productType != null && !productType.isEmpty()) {
            products = productService.getProductsByType(productType);
        } else {
            products = productService.getAllProducts();
        }
        return Result.success(products);
    }

    /**
     * 根据ID查询商品
     */
    @GetMapping("/{id}")
    public Result<Product> getProductById(@PathVariable Long id) {
        Product product = productService.getProductById(id);
        if (product != null) {
            return Result.success(product);
        }
        return Result.error("商品不存在");
    }

    /**
     * 兑换商品
     */
    @PostMapping("/redeem/{id}")
    public Result<Void> redeemProduct(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error(401, "请先登录");
        }
        
        try {
            if (productService.redeemProduct(user.getId(), id)) {
                return Result.success();
            }
            return Result.error("兑换失败");
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 查询我的兑换记录
     */
    @GetMapping("/my-redemptions")
    public Result<?> getMyRedemptions(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error(401, "请先登录");
        }
        return Result.success(redemptionRecordMapper.selectByUserId(user.getId()));
    }

    /**
     * 添加商品(管理员)
     */
    @PostMapping("/add")
    public Result<Void> addProduct(@RequestBody Product product, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRoleType())) {
            return Result.error(403, "无权限");
        }
        
        if (productService.addProduct(product)) {
            return Result.success();
        }
        return Result.error("添加失败");
    }

    /**
     * 更新商品(管理员)
     */
    @PutMapping("/update")
    public Result<Void> updateProduct(@RequestBody Product product, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRoleType())) {
            return Result.error(403, "无权限");
        }
        
        if (productService.updateProduct(product)) {
            return Result.success();
        }
        return Result.error("更新失败");
    }

    /**
     * 删除商品(管理员)
     */
    @DeleteMapping("/delete/{id}")
    public Result<Void> deleteProduct(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRoleType())) {
            return Result.error(403, "无权限");
        }
        
        if (productService.deleteProduct(id)) {
            return Result.success();
        }
        return Result.error("删除失败");
    }
}
