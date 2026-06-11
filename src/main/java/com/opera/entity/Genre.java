package com.opera.entity;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 戏曲剧种实体类
 */
@Data
public class Genre implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 剧种ID
     */
    private Long id;

    /**
     * 剧种编号
     */
    private String genreCode;

    /**
     * 剧种名称
     */
    private String genreName;

    /**
     * 起源地
     */
    private String originPlace;

    /**
     * 艺术特点
     */
    private String artFeatures;

    /**
     * 代表剧目简介
     */
    private String representativeOperas;

    /**
     * 剧种图片URL
     */
    private String imageUrl;

    /**
     * 代表剧目数
     */
    private Integer operaCount;

    /**
     * 排序序号
     */
    private Integer sortOrder;

    /**
     * 状态: 1-启用, 0-禁用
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
