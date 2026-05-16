package com.campus.treehole.mapper;

import com.campus.treehole.entity.Message;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

/**
 * 私信 Mapper 接口
 */
@Mapper
public interface MessageMapper {
    @org.apache.ibatis.annotations.Insert("INSERT INTO message (sender_id, receiver_id, content, is_read, read_at, status, created_at) " +
            "VALUES (#{senderId}, #{receiverId}, #{content}, #{isRead}, #{readAt}, #{status}, NOW())")
    @org.apache.ibatis.annotations.Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Message message);

    @org.apache.ibatis.annotations.Select("SELECT * FROM message WHERE (sender_id = #{userId1} AND receiver_id = #{userId2}) OR (sender_id = #{userId2} AND receiver_id = #{userId1}) ORDER BY created_at ASC")
    List<Message> selectChatHistory(@org.apache.ibatis.annotations.Param("userId1") Long userId1, @org.apache.ibatis.annotations.Param("userId2") Long userId2);
}
