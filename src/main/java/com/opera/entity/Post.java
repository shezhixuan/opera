package com.opera.entity;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 票友论坛帖子实体类
 */
@Data
public class Post implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 帖子ID
     */
    private Long id;

    /**
     * 作者ID
     */
    private Long userId;

    /**
     * 话题标签
     */
    private String topicTag;

    /**
     * 帖子标题
     */
    private String title;

    /**
     * 帖子内容
     */
    private String content;

    /**
     * 图片URL列表(JSON格式)
     */
    private String images;

    /**
     * 浏览次数
     */
    private Integer viewCount;

    /**
     * 评论数量
     */
    private Integer commentCount;

    /**
     * 点赞数量
     */
    private Integer likeCount;

    /**
     * 审核状态: 0-待审核, 1-已通过, 2-未通过
     */
    private Integer auditStatus;

    /**
     * 审核时间
     */
    private Date auditTime;

    /**
     * 审核人ID
     */
    private Long auditorId;

    /**
     * 状态: 1-正常, 0-已删除
     */
    private Integer status;

    /**
     * 发帖时间
     */
    private Date createdTime;

    /**
     * 更新时间
     */
    private Date updatedTime;
    
    /**
     * 作者昵称(非数据库字段)
     */
    private String userName;
    
    /**
     * 作者头像(非数据库字段)
     */
    private String userAvatar;
}
