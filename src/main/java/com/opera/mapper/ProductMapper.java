package com.opera.mapper;

import com.opera.entity.Product;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 商品Mapper接口
 */
@Mapper
public interface ProductMapper {

    /**
     * 查询所有上架商品
     */
    @Select("SELECT * FROM product WHERE status = 1 ORDER BY sort_order ASC, created_time DESC")
    List<Product> selectAll();

    /**
     * 根据商品类型查询
     */
    @Select("SELECT * FROM product WHERE product_type = #{productType} AND status = 1 " +
            "ORDER BY sort_order ASC, created_time DESC")
    List<Product> selectByType(String productType);

    /**
     * 根据ID查询商品
     */
    @Select("SELECT * FROM product WHERE id = #{id}")
    Product selectById(Long id);

    /**
     * 插入商品
     */
    @Insert("INSERT INTO product(product_name, product_type, required_points, stock_quantity, " +
            "description, cover_image, is_limited, sort_order, status) " +
            "VALUES(#{productName}, #{productType}, #{requiredPoints}, #{stockQuantity}, " +
            "#{description}, #{coverImage}, #{isLimited}, #{sortOrder}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Product product);

    /**
     * 更新商品
     */
    @Update("UPDATE product SET product_name=#{productName}, product_type=#{productType}, " +
            "required_points=#{requiredPoints}, stock_quantity=#{stockQuantity}, " +
            "description=#{description}, cover_image=#{coverImage}, is_limited=#{isLimited}, " +
            "sort_order=#{sortOrder}, status=#{status} WHERE id=#{id}")
    int update(Product product);

    /**
     * 减少库存
     */
    @Update("UPDATE product SET stock_quantity = stock_quantity - 1 WHERE id = #{id} AND stock_quantity > 0")
    int decreaseStock(Long id);

    /**
     * 删除商品
     */
    @Delete("DELETE FROM product WHERE id = #{id}")
    int deleteById(Long id);
}
