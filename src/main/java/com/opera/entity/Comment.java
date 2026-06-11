package com.opera.entity;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 评论实体类
 */
@Data
public class Comment implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 评论ID
     */
    private Long id;

    /**
     * 目标类型: POST-帖子, OPERA-剧目, ARTICLE-文章
     */
    private String targetType;

    /**
     * 目标ID
     */
    private Long targetId;

    /**
     * 评论者ID
     */
    private Long userId;

    /**
     * 父评论ID(用于回复)
     */
    private Long parentId;

    /**
     * 评论内容
     */
    private String content;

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
     * 评论时间
     */
    private Date createdTime;

    /**
     * 更新时间
     */
    private Date updatedTime;
    
    /**
     * 评论者昵称(非数据库字段)
     */
    private String userName;
    
    /**
     * 评论者头像(非数据库字段)
     */
    private String userAvatar;
}
