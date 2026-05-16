package com.campus.treehole.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 私信实体类
 * 对应数据库表：message
 */
@Data
public class Message {

    /** 私信主键 ID */
    private Long id;

    /** 发送方用户 ID */
    private Long senderId;

    /** 接收方用户 ID */
    private Long receiverId;

    /** 私信正文内容 */
    private String content;

    /** 是否已读：0=未读，1=已读 */
    private Integer isRead = 0;

    /** 阅读时间 */
    private LocalDateTime readAt;

    /** 消息状态：0=已撤回，1=正常 */
    private Integer status = 1;

    /** 发送时间 */
    private LocalDateTime createdAt;
}
