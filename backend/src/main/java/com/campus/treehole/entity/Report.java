package com.campus.treehole.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 举报记录实体类
 * 对应数据库表：report
 */
@Data
public class Report {

    /** 举报记录主键 ID */
    private Long id;

    /** 举报人用户 ID */
    private Long reporterId;

    /** 举报目标类型：1=帖子，2=评论 */
    private Integer targetType;

    /** 被举报内容 ID */
    private Long targetId;

    /** 举报原因 */
    private String reason;

    /** 补充说明 */
    private String description;

    /** 处理状态：0=待处理，1=已处理-违规，2=已处理-无问题，3=已忽略 */
    private Integer status = 0;

    /** 处理管理员 ID */
    private Long handledBy;

    /** 管理员处理备注 */
    private String handleNote;

    /** 处理时间 */
    private LocalDateTime handledAt;

    /** 举报时间 */
    private LocalDateTime createdAt;
}
