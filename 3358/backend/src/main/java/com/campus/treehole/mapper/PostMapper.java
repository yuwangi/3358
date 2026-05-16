package com.campus.treehole.mapper;

import java.util.List;
import com.campus.treehole.entity.Post;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 帖子 Mapper 接口
 */
@Mapper
public interface PostMapper {

    /**
     * 分页查询帖子列表（支持标签过滤）
     * @param tag 标签筛选（null 表示不过滤）
     * @return 帖子列表
     */
    List<Post> selectPostPage(@Param("tag") String tag);

    void insert(Post post);
    
    @org.apache.ibatis.annotations.Select("SELECT * FROM post WHERE id = #{id} AND deleted_at IS NULL")
    Post selectById(Long id);

    void updateById(Post post);
}
