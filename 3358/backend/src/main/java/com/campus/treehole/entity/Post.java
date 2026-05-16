package com.campus.treehole.entity;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 动态帖子实体类
 * 对应数据库表：post
 */
@Data
public class Post {

    /** 帖子主键 ID */
    private Long id;

    /** 发帖用户 ID */
    private Long userId;

    /** 帖子标题（可选） */
    private String title;

    /** 帖子正文内容 */
    private String content;

    /** 标签分类 */
    private String tag;

    /** 图片地址列表（JSON数组） */
    private List<String> imageUrls;

    /** 点赞数 */
    private Integer likeCount = 0;

    /** 评论数 */
    private Integer commentCount = 0;

    /** 浏览数 */
    private Integer viewCount = 0;

    /** 帖子状态：0=已删除，1=正常，2=审核中，3=违规屏蔽 */
    private Integer status = 1;

    /** 是否置顶：0=否，1=是 */
    private Integer isTop = 0;

    /** 发布时间 */
    private LocalDateTime createdAt;

    /** 更新时间 */
    private LocalDateTime updatedAt;

    /** 软删除时间（逻辑删除） */
    private LocalDateTime deletedAt;
}
