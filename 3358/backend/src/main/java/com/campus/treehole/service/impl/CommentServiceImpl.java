package com.campus.treehole.service.impl;

import com.campus.treehole.common.enums.ResultCode;
import com.campus.treehole.entity.Comment;
import com.campus.treehole.entity.Post;
import com.campus.treehole.exception.BusinessException;
import com.campus.treehole.mapper.CommentMapper;
import com.campus.treehole.model.dto.CommentCreateDTO;
import com.campus.treehole.service.CommentService;
import com.campus.treehole.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 评论服务实现类
 */
@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentMapper commentMapper;


    @Autowired
    private PostService postService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Comment createComment(Long userId, CommentCreateDTO dto) {
        // 1. 检查帖子是否存在
        Post post = postService.getById(dto.getPostId());
        if (post == null) {
            throw new BusinessException(ResultCode.POST_NOT_FOUND);
        }

        // 2. 创建评论
        // *** 核心业务逻辑：评论发布与层级关联 ***
        // 支持楼中楼机制：如果 parentId 不为 0，则为对某条评论的回复
        Comment comment = new Comment();
        comment.setPostId(dto.getPostId());
        comment.setUserId(userId);
        comment.setParentId(dto.getParentId());
        comment.setReplyToId(dto.getReplyToId());
        comment.setContent(dto.getContent());
        comment.setStatus(1);
        
        commentMapper.insert(comment);

        // 3. 更新帖子评论数
        post.setCommentCount(post.getCommentCount() + 1);
        postService.updateById(post);

        return comment;
    }

    @Override
    public List<Comment> getTopComments(Long postId) {
        return commentMapper.selectByPostIdAndParentId(postId, 0L);
    }
}
