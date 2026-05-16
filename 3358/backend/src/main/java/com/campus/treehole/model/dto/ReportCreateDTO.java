package com.campus.treehole.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 举报请求 DTO
 */
@Data
public class ReportCreateDTO {

    /** 举报目标类型：1=帖子，2=评论 */
    @NotNull(message = "举报类型不能为空")
    private Integer targetType;

    /** 被举报内容 ID */
    @NotNull(message = "被举报内容 ID 不能为空")
    private Long targetId;

    /** 举报原因 */
    @NotBlank(message = "举报原因不能为空")
    private String reason;

    /** 补充说明 */
    @Size(max = 500, message = "描述内容不能超过 500 个字符")
    private String description;
}
