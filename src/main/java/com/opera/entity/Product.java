package com.opera.entity;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 积分商城商品实体类
 */
@Data
public class Product implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 商品ID
     */
    private Long id;

    /**
     * 商品名称
     */
    private String productName;

    /**
     * 商品类型: 数字权益/实体周边/演出票务
     */
    private String productType;

    /**
     * 所需积分
     */
    private Integer requiredPoints;

    /**
     * 库存数量
     */
    private Integer stockQuantity;

    /**
     * 商品描述
     */
    private String description;

    /**
     * 封面图URL
     */
    private String coverImage;

    /**
     * 是否限量: 1-是, 0-否
     */
    private Integer isLimited;

    /**
     * 排序序号
     */
    private Integer sortOrder;

    /**
     * 状态: 1-上架, 0-下架
     */
    private Integer status;

    /**
     * 创建时间
     */
    private Date createdTime;

    /**
     * 更新时间
     */
    private Date updatedTime;
}
