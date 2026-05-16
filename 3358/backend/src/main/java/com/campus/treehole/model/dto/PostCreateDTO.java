package com.campus.treehole.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

/**
 * 发布帖子请求 DTO
 */
@Data
public class PostCreateDTO {

    /** 标题（可选） */
    @Size(max = 100, message = "标题长度不能超过 100 个字符")
    private String title;

    /** 内容（必填） */
    @NotBlank(message = "帖子内容不能为空")
    @Size(max = 2000, message = "内容长度不能超过 2000 个字符")
    private String content;

    /** 标签（如：学业、感情、吐槽） */
    @Size(max = 20, message = "标签长度不能超过 20 个字符")
    private String tag;

    /** 图片列表 */
    @Size(max = 9, message = "最多只能上传 9 张图片")
    private List<String> imageUrls;
}
