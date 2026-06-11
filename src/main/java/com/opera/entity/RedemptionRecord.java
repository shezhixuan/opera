package com.opera.entity;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 积分兑换记录实体类
 */
@Data
public class RedemptionRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 记录ID
     */
    private Long id;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 商品ID
     */
    private Long productId;

    /**
     * 商品名称
     */
    private String productName;

    /**
     * 使用积分
     */
    private Integer pointsUsed;

    /**
     * 兑换时间
     */
    private Date redemptionTime;

    /**
     * 状态: PENDING-待处理, COMPLETED-已完成, CANCELLED-已取消
     */
    private String status;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建时间
     */
    private Date createdTime;

    /**
     * 更新时间
     */
    private Date updatedTime;
}
