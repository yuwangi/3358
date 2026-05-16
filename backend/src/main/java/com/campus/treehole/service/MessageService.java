package com.campus.treehole.service;

import com.campus.treehole.entity.Message;

import java.util.List;

/**
 * 私信服务接口
 */
public interface MessageService {
    
    /**
     * 发送私信
     */
    Message sendMessage(Long senderId, Long receiverId, String content);

    /**
     * 获取聊天记录
     */
    List<Message> getChatHistory(Long userId1, Long userId2);
}
