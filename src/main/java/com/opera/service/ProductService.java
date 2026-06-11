package com.opera.service;

import com.opera.entity.PointsLog;
import com.opera.entity.Product;
import com.opera.entity.RedemptionRecord;
import com.opera.entity.User;
import com.opera.mapper.PointsLogMapper;
import com.opera.mapper.ProductMapper;
import com.opera.mapper.RedemptionRecordMapper;
import com.opera.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * 商品Service
 */
@Service
public class ProductService {

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private RedemptionRecordMapper redemptionRecordMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PointsLogMapper pointsLogMapper;

    /**
     * 查询所有商品
     */
    public List<Product> getAllProducts() {
        return productMapper.selectAll();
    }

    /**
     * 根据类型查询商品
     */
    public List<Product> getProductsByType(String productType) {
        return productMapper.selectByType(productType);
    }

    /**
     * 根据ID查询商品
     */
    public Product getProductById(Long id) {
        return productMapper.selectById(id);
    }

    /**
     * 兑换商品
     */
    @Transactional
    public boolean redeemProduct(Long userId, Long productId) {
        // 查询商品信息
        Product product = productMapper.selectById(productId);
        if (product == null || product.getStatus() == 0) {
            throw new RuntimeException("商品不存在或已下架");
        }

        // 检查库存
        if (product.getStockQuantity() <= 0) {
            throw new RuntimeException("商品库存不足");
        }

        // 查询用户积分
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        // 检查积分是否足够
        if (user.getPoints() < product.getRequiredPoints()) {
            throw new RuntimeException("积分不足");
        }

        // 扣除库存
        int updateStock = productMapper.decreaseStock(productId);
        if (updateStock == 0) {
            throw new RuntimeException("库存不足");
        }

        // 扣除积分
        int pointsBefore = user.getPoints();
        int pointsChange = -product.getRequiredPoints();
        userMapper.updatePoints(userId, pointsChange);

        // 记录兑换记录
        RedemptionRecord record = new RedemptionRecord();
        record.setUserId(userId);
        record.setProductId(productId);
        record.setProductName(product.getProductName());
        record.setPointsUsed(product.getRequiredPoints());
        record.setRedemptionTime(new Date());
        record.setStatus("PENDING");
        redemptionRecordMapper.insert(record);

        // 记录积分流水
        PointsLog log = new PointsLog();
        log.setUserId(userId);
        log.setChangeType("CONSUME");
        log.setChangeReason("兑换商品：" + product.getProductName());
        log.setPointsChange(pointsChange);
        log.setPointsBefore(pointsBefore);
        log.setPointsAfter(pointsBefore + pointsChange);
        log.setRelatedId(productId);
        pointsLogMapper.insert(log);

        return true;
    }

    /**
     * 添加商品
     */
    public boolean addProduct(Product product) {
        // 确保新增商品的状态为上架(1)
        product.setStatus(1);
        // 如果没有设置排序，则设置默认排序
        if (product.getSortOrder() == null) {
            product.setSortOrder(99);
        }
        // 如果没有设置是否限量，则默认为否(0)
        if (product.getIsLimited() == null) {
            product.setIsLimited(0);
        }
        return productMapper.insert(product) > 0;
    }

    /**
     * 更新商品
     */
    public boolean updateProduct(Product product) {
        return productMapper.update(product) > 0;
    }

    /**
     * 删除商品
     */
    public boolean deleteProduct(Long id) {
        return productMapper.deleteById(id) > 0;
    }
}
