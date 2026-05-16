package com.campus.treehole.controller;

import com.campus.treehole.common.Result;
import com.campus.treehole.entity.Report;
import com.campus.treehole.model.dto.ReportCreateDTO;
import com.campus.treehole.service.ReportService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 举报控制器
 */
@RestController
@RequestMapping("/reports")
public class ReportController {

    @Autowired
    private ReportService reportService;

    /**
     * 提交举报
     */
    @PostMapping
    public Result<Report> create(@RequestBody @Valid ReportCreateDTO dto) {
        // 核心权限校验：获取真实举报人 ID，防止匿名滥用
        Long currentUserId = com.campus.treehole.common.utils.AuthContext.getCurrentUserId();
        if (currentUserId == null) {
            throw new com.campus.treehole.exception.BusinessException(com.campus.treehole.common.enums.ResultCode.UNAUTHORIZED);
        }
        return Result.success(reportService.createReport(currentUserId, dto));
    }
}
