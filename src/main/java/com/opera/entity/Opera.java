package com.opera.entity;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 经典剧目实体类
 */
@Data
public class Opera implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 剧目ID
     */
    private Long id;

    /**
     * 剧目编号
     */
    private String operaCode;

    /**
     * 剧目名称
     */
    private String operaName;

    /**
     * 所属剧种ID
     */
    private Long genreId;

    /**
     * 主演
     */
    private String mainActor;

    /**
     * 剧情简介
     */
    private String plotSummary;

    /**
     * 艺术特色
     */
    private String artFeatures;

    /**
     * 海报URL
     */
    private String posterUrl;

    /**
     * 视频链接
     */
    private String videoUrl;

    /**
     * 音频链接
     */
    private String audioUrl;

    /**
     * 演出年份
     */
    private String performanceYear;

    /**
     * 浏览次数
     */
    private Integer viewCount;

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
