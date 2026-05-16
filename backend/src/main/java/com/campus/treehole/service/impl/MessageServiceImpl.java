package com.campus.treehole.service.impl;

import com.campus.treehole.common.enums.ResultCode;
import com.campus.treehole.entity.Message;
import com.campus.treehole.exception.BusinessException;
import com.campus.treehole.mapper.MessageMapper;
import com.campus.treehole.service.MessageService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 私信服务实现类
 */
@Service
public class MessageServiceImpl implements MessageService {

    @org.springframework.beans.factory.annotation.Autowired
    private MessageMapper messageMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Message sendMessage(Long senderId, Long receiverId, String content) {
        if (senderId.equals(receiverId)) {
            throw new BusinessException(ResultCode.MESSAGE_CANNOT_SEND_SELF);
        }

        Message msg = new Message();
        msg.setSenderId(senderId);
        msg.setReceiverId(receiverId);
        msg.setContent(content);
        msg.setIsRead(0);
        msg.setStatus(1);
        // *** 核心业务逻辑：私信发送与验证 ***
        // 防止自己给自己发送私信的异常行为
        msg.setStatus(1);
        
        messageMapper.insert(msg);
        return msg;
    }

    @Override
    public List<Message> getChatHistory(Long userId1, Long userId2) {
        return messageMapper.selectChatHistory(userId1, userId2);
    }
}
