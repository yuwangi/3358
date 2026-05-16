package com.campus.treehole.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 匿名用户实体类
 * 对应数据库表：anon_user
 */
@Data
public class AnonUser {

    /** 用户主键 ID */
    private Long id;

    /** 匿名令牌标识（UUID，前端本地持久化） */
    private String tokenId;

    /** 系统随机分配的匿名昵称 */
    private String nickname;

    /** 头像编号 */
    private Integer avatarIndex = 0;

    /** 密码哈希（BCrypt） */
    private String password;

    /** 账号状态：0=封禁，1=正常 */
    private Integer status = 1;

    /** 封号原因 */
    private String banReason;

    /** 封号截止时间 */
    private LocalDateTime banExpiredAt;

    /** 发帖总数 */
    private Integer postCount = 0;

    /** 评论总数 */
    private Integer commentCount = 0;

    /** 创建时间 */
    private LocalDateTime createdAt;

    /** 更新时间 */
    private LocalDateTime updatedAt;
}
