package com.opera.entity;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 戏曲知识文章实体类
 */
@Data
public class KnowledgeArticle implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 文章ID
     */
    private Long id;

    /**
     * 文章标题
     */
    private String title;

    /**
     * 分类
     */
    private String category;

    /**
     * 富文本内容
     */
    private String content;

    /**
     * 封面图片URL
     */
    private String coverImage;

    /**
     * 作者ID
     */
    private Long authorId;

    /**
     * 阅读次数
     */
    private Integer viewCount;

    /**
     * 发布日期
     */
    private Date publishDate;

    /**
     * 状态: 1-已发布, 0-草稿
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
    
    /**
     * 作者昵称(非数据库字段)
     */
    private String authorName;
}
