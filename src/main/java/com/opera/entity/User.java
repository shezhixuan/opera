package com.opera.entity;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 用户实体类
 */
@Data
public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    private Long id;

    /**
     * 用户名
     */
    private String username;

    /**
     * 密码(明文)
     */
    private String password;

    /**
     * 昵称
     */
    private String nickname;

    /**
     * 注册邮箱
     */
    private String email;

    /**
     * 绑定手机
     */
    private String phone;

    /**
     * 头像URL
     */
    private String avatarUrl;

    /**
     * 角色类型: ADMIN-管理员, USER-注册用户
     */
    private String roleType;

    /**
     * 积分余额
     */
    private Integer points;

    /**
     * 状态: 1-正常, 0-禁用
     */
    private Integer status;

    /**
     * 注册时间
     */
    private Date createdTime;

    /**
     * 更新时间
     */
    private Date updatedTime;
}
