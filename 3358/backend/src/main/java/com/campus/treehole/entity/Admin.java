package com.campus.treehole.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 管理员实体类
 * 对应数据库表：admin
 */
@Data
public class Admin {

    /** 管理员主键 ID */
    private Long id;

    /** 登录账号 */
    private String username;

    /** 密码哈希 */
    private String password;

    /** 管理员昵称 */
    private String nickname;

    /** 联系邮箱 */
    private String email;

    /** 角色等级：1=普通管理员，2=超级管理员 */
    private Integer role = 1;

    /** 账号状态：0=禁用，1=正常 */
    private Integer status = 1;

    /** 最后登录时间 */
    private LocalDateTime lastLogin;

    /** 创建时间 */
    private LocalDateTime createdAt;

    /** 更新时间 */
    private LocalDateTime updatedAt;
}
