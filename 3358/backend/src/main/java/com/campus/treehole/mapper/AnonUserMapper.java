package com.campus.treehole.mapper;

import com.campus.treehole.entity.AnonUser;
import org.apache.ibatis.annotations.Mapper;

/**
 * 匿名用户 Mapper 接口
 * 继承 BaseMapper 获得基础 CRUD 能力
 */
@Mapper
public interface AnonUserMapper {
    /**
     * 根据 tokenId 查询匿名用户
     * @param tokenId 匿名令牌标识
     * @return 匿名用户
     */
    @org.apache.ibatis.annotations.Select("SELECT * FROM anon_user WHERE token_id = #{tokenId}")
    AnonUser selectByTokenId(String tokenId);

    @org.apache.ibatis.annotations.Insert("INSERT INTO anon_user (token_id, nickname, avatar_index, status, post_count, comment_count) " +
            "VALUES (#{tokenId}, #{nickname}, #{avatarIndex}, #{status}, #{postCount}, #{commentCount})")
    @org.apache.ibatis.annotations.Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(AnonUser user);

    /**
     * 更新匿名用户的发帖数
     * @param id 用户主键
     */
    @org.apache.ibatis.annotations.Update("UPDATE anon_user SET post_count = post_count + 1 WHERE id = #{id}")
    void incrementPostCount(Long id);
    
    /**
     * 更新匿名用户的评论数
     * @param id 用户主键
     */
    @org.apache.ibatis.annotations.Update("UPDATE anon_user SET comment_count = comment_count + 1 WHERE id = #{id}")
    void incrementCommentCount(Long id);

    /**
     * 根据 ID 查询匿名用户
     * @param id 用户主键
     * @return 匿名用户
     */
    @org.apache.ibatis.annotations.Select("SELECT * FROM anon_user WHERE id = #{id}")
    AnonUser selectById(Long id);
}
