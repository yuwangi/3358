package com.campus.treehole.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.campus.treehole.common.enums.ResultCode;
import com.campus.treehole.entity.Post;
import com.campus.treehole.exception.BusinessException;
import com.campus.treehole.mapper.PostMapper;
import com.campus.treehole.model.dto.PostCreateDTO;
import com.campus.treehole.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 帖子服务实现类
 */
@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostMapper postMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Post createPost(Long userId, PostCreateDTO dto) {
        Post post = new Post();
        post.setUserId(userId);
        post.setTitle(dto.getTitle());
        post.setContent(dto.getContent());
        post.setTag(dto.getTag());
        post.setImageUrls(dto.getImageUrls());
        // 核心逻辑：创建帖子并设置初始状态
        // 1. 设置发帖人 ID，该 ID 已在 Controller 层由 AuthContext 校验
        // 2. 初始状态置为 1 (正常)。
        // 审核策略说明：后续可扩展“内容违规自动检测”逻辑，若命中关键词，则 status 设为 2 (待人工审核)。
        post.setStatus(1); 
        
        save(post);
        return post;
    }

    @Override
    public PageInfo<Post> getPostPage(int pageNum, int pageSize, String tag) {
        PageHelper.startPage(pageNum, pageSize);
        java.util.List<Post> posts = postMapper.selectPostPage(tag);
        return new PageInfo<>(posts);
    }

    @Override
    public Post getById(Long id) {
        return postMapper.selectById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateById(Post post) {
        postMapper.updateById(post);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void likePost(Long postId) {
        Post post = getById(postId);
        if (post == null) {
            throw new BusinessException(ResultCode.POST_NOT_FOUND);
        }
        
        // 简单增加点赞数（真实业务可能需要防止重复点赞）
        post.setLikeCount(post.getLikeCount() + 1);
        postMapper.updateById(post);
    }
    
    // 内部调用，使用 XML 保存或直接调 Mapper
    private void save(Post post) {
        postMapper.insert(post);
    }
}
