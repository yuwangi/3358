package com.campus.treehole.mapper;

import com.campus.treehole.entity.Comment;
import org.apache.ibatis.annotations.Mapper;

/**
 * 评论 Mapper 接口
 */
@Mapper
public interface CommentMapper {
    @org.apache.ibatis.annotations.Insert("INSERT INTO comment (post_id, user_id, parent_id, reply_to_id, content, like_count, status, created_at, updated_at) " +
            "VALUES (#{postId}, #{userId}, #{parentId}, #{replyToId}, #{content}, #{likeCount}, #{status}, NOW(), NOW())")
    @org.apache.ibatis.annotations.Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Comment comment);

    @org.apache.ibatis.annotations.Select("SELECT * FROM comment WHERE post_id = #{postId} AND parent_id = #{parentId} AND status = 1 ORDER BY created_at ASC")
    java.util.List<Comment> selectByPostIdAndParentId(@org.apache.ibatis.annotations.Param("postId") Long postId, @org.apache.ibatis.annotations.Param("parentId") Long parentId);
}
