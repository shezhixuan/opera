package com.opera.entity;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 用户收藏实体类
 */
@Data
public class UserFavorite implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 收藏ID
     */
    private Long id;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 目标类型: OPERA-剧目, CELEBRITY-名家, ARTICLE-文章
     */
    private String targetType;

    /**
     * 目标ID
     */
    private Long targetId;

    /**
     * 收藏时间
     */
    private Date createdTime;
}
