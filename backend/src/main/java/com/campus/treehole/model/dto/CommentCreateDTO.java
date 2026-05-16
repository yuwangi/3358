package com.campus.treehole.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 发表评论请求 DTO
 */
@Data
public class CommentCreateDTO {

    /** 帖子 ID */
    @NotNull(message = "帖子 ID 不能为空")
    private Long postId;

    /** 父评论 ID（0 代表一级评论） */
    private Long parentId = 0L;

    /** 被回复的评论 ID（楼中楼回复时必填） */
    private Long replyToId;

    /** 评论内容 */
    @NotBlank(message = "评论内容不能为空")
    @Size(max = 500, message = "评论长度不能超过 500 个字符")
    private String content;
}
