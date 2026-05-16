package com.campus.treehole.controller;

import com.github.pagehelper.PageInfo;
import com.campus.treehole.common.Result;
import com.campus.treehole.entity.Post;
import com.campus.treehole.model.dto.PostCreateDTO;
import com.campus.treehole.service.PostService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 帖子控制器
 */
@RestController
@RequestMapping("/posts")
public class PostController {

    @Autowired
    private PostService postService;

    /**
     * 获取帖子列表（分页）
     */
    @GetMapping
    public Result<PageInfo<Post>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String tag) {
        // 全局鉴权：即使是查看列表，也要求拥有匿名令牌
        if (com.campus.treehole.common.utils.AuthContext.getCurrentUserId() == null) {
            throw new com.campus.treehole.exception.BusinessException(com.campus.treehole.common.enums.ResultCode.UNAUTHORIZED);
        }
        return Result.success(postService.getPostPage(page, size, tag));
    }

    /**
     * 获取帖子详情
     */
    @GetMapping("/{id}")
    public Result<Post> getById(@PathVariable Long id) {
        if (com.campus.treehole.common.utils.AuthContext.getCurrentUserId() == null) {
            throw new com.campus.treehole.exception.BusinessException(com.campus.treehole.common.enums.ResultCode.UNAUTHORIZED);
        }
        Post post = postService.getById(id);
        return Result.success(post);
    }

    /**
     * 发布帖子
     * 注意：实际开发中通过 Token 获取当前登录用户 ID，此处临时指定为 1
     */
    @PostMapping
    public Result<Post> create(@RequestBody @Valid PostCreateDTO dto) {
        // 核心权限控制：从 AuthContext 中获取经过拦截器校验后的当前用户 ID
        Long currentUserId = com.campus.treehole.common.utils.AuthContext.getCurrentUserId();
        if (currentUserId == null) {
            // 如果未携带 Token 或 Token 无效，则拦截发帖操作
            throw new com.campus.treehole.exception.BusinessException(com.campus.treehole.common.enums.ResultCode.UNAUTHORIZED);
        }
        return Result.success(postService.createPost(currentUserId, dto));
    }

    /**
     * 帖子点赞
     */
    @PostMapping("/{id}/like")
    public Result<Void> like(@PathVariable Long id) {
        postService.likePost(id);
        return Result.success();
    }
}
