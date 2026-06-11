package com.opera.entity;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 积分流水实体类
 */
@Data
public class PointsLog implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 流水ID
     */
    private Long id;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 变动类型: EARN-获得, CONSUME-消费
     */
    private String changeType;

    /**
     * 变动原因
     */
    private String changeReason;

    /**
     * 积分变动(正数为增加,负数为减少)
     */
    private Integer pointsChange;

    /**
     * 变动前积分
     */
    private Integer pointsBefore;

    /**
     * 变动后积分
     */
    private Integer pointsAfter;

    /**
     * 关联ID(帖子ID/商品ID等)
     */
    private Long relatedId;

    /**
     * 创建时间
     */
    private Date createdTime;
}
