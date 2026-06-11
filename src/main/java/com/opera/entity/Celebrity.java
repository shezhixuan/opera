package com.opera.entity;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 戏曲名家实体类
 */
@Data
public class Celebrity implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 名家ID
     */
    private Long id;

    /**
     * 名家编号
     */
    private String celebrityCode;

    /**
     * 名家姓名
     */
    private String celebrityName;

    /**
     * 所属剧种ID
     */
    private Long genreId;

    /**
     * 活跃年代
     */
    private String activeYears;

    /**
     * 生平简介
     */
    private String biography;

    /**
     * 代表剧目
     */
    private String representativeWorks;

    /**
     * 照片URL
     */
    private String photoUrl;

    /**
     * 艺术成就
     */
    private String achievements;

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
    
    /**
     * 关联的剧种名称(非数据库字段)
     */
    private String genreName;
}
