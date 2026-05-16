package com.campus.treehole.controller;

import com.campus.treehole.common.Result;
import com.campus.treehole.entity.Comment;
import com.campus.treehole.model.dto.CommentCreateDTO;
import com.campus.treehole.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 评论控制器
 */
@RestController
@RequestMapping("/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    /**
     * 发表评论
     */
    @PostMapping
    public Result<Comment> create(@RequestBody @Valid CommentCreateDTO dto) {
        // 核心权限探测：从 AuthContext 获取当前登录用户 ID，避免硬编码 mock 用户
        Long currentUserId = com.campus.treehole.common.utils.AuthContext.getCurrentUserId();
        if (currentUserId == null) {
            throw new com.campus.treehole.exception.BusinessException(com.campus.treehole.common.enums.ResultCode.UNAUTHORIZED);
        }
        return Result.success(commentService.createComment(currentUserId, dto));
    }

    /**
     * 获取帖子的一级评论列表
     */
    @GetMapping("/post/{postId}")
    public Result<List<Comment>> listTop(@PathVariable Long postId) {
        if (com.campus.treehole.common.utils.AuthContext.getCurrentUserId() == null) {
            throw new com.campus.treehole.exception.BusinessException(com.campus.treehole.common.enums.ResultCode.UNAUTHORIZED);
        }
        return Result.success(commentService.getTopComments(postId));
    }
}
