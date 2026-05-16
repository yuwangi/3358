package com.campus.treehole.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 评论实体类
 * 对应数据库表：comment
 * 支持二级评论：parent_id = 0 为一级评论，否则为回复
 */
@Data
public class Comment {

    /** 评论主键 ID */
    private Long id;

    /** 所属帖子 ID */
    private Long postId;

    /** 评论用户 ID */
    private Long userId;

    /** 父评论 ID（0 = 一级评论） */
    private Long parentId = 0L;

    /** 被回复的评论 ID */
    private Long replyToId;

    /** 评论内容 */
    private String content;

    /** 点赞数 */
    private Integer likeCount = 0;

    /** 状态：0=已删除，1=正常，2=违规屏蔽 */
    private Integer status = 1;

    /** 评论时间 */
    private LocalDateTime createdAt;

    /** 更新时间 */
    private LocalDateTime updatedAt;

    /** 软删除时间 */
    private LocalDateTime deletedAt;
}
