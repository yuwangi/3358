package com.campus.treehole.controller;

import com.campus.treehole.common.Result;
import com.campus.treehole.common.enums.ResultCode;
import com.campus.treehole.common.utils.AuthContext;
import com.campus.treehole.entity.Message;
import com.campus.treehole.exception.BusinessException;
import com.campus.treehole.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 私信控制器
 */
@RestController
@RequestMapping("/messages")
public class MessageController {

    @Autowired
    private MessageService messageService;

    @PostMapping("/send")
    public Result<Message> send(@RequestParam Long receiverId, @RequestBody String content) {
        // 核心信息校验：从 AuthContext 获取真实发送人 ID，杜绝模拟数据
        Long currentUserId = AuthContext.getCurrentUserId();
        if (currentUserId == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }
        return Result.success(messageService.sendMessage(currentUserId, receiverId, content));
    }

    /**
     * 获取与某人的聊天历史
     */
    @GetMapping("/history/{targetUserId}")
    public Result<List<Message>> history(@PathVariable Long targetUserId) {
        Long currentUserId = AuthContext.getCurrentUserId();
        if (currentUserId == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }
        return Result.success(messageService.getChatHistory(currentUserId, targetUserId));
    }
}
