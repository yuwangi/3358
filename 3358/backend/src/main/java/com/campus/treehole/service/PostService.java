package com.campus.treehole.service;
import com.github.pagehelper.PageInfo;
import com.campus.treehole.entity.Post;
import com.campus.treehole.model.dto.PostCreateDTO;

/**
 * 帖子服务接口
 */
public interface PostService {

    /**
     * 发布帖子
     * @param userId 发布者 ID
     * @param dto 帖子内容
     * @return 发布的帖子对象
     */
    Post createPost(Long userId, PostCreateDTO dto);

    /**
     * 分页查询帖子
     * @param page 页码
     * @param size 每页数量
     * @param tag 标签筛选
     * @return 分页结果
     */
    PageInfo<Post> getPostPage(int page, int size, String tag);

    /**
     * 更新帖子信息
     */
    void updateById(Post post);

    /**
     * 获取帖子详情
     */
    Post getById(Long id);

    /**
     * 点赞帖子
     * @param postId 帖子 ID
     */
    void likePost(Long postId);
}
