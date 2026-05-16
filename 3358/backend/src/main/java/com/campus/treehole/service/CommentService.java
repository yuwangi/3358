package com.campus.treehole.service;

import com.campus.treehole.entity.Comment;
import com.campus.treehole.model.dto.CommentCreateDTO;

import java.util.List;

/**
 * 评论服务接口
 */
public interface CommentService {

    /**
     * 发表评论
     * @param userId 评论者 ID
     * @param dto 评论内容
     * @return 评论对象
     */
    Comment createComment(Long userId, CommentCreateDTO dto);

    /**
     * 获取帖子的顶级评论列表
     * @param postId 帖子 ID
     * @return 评论列表
     */
    List<Comment> getTopComments(Long postId);
}
