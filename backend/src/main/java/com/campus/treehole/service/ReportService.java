package com.campus.treehole.service;

import com.campus.treehole.entity.Report;
import com.campus.treehole.model.dto.ReportCreateDTO;

/**
 * 举报服务接口
 */
public interface ReportService {
    
    /**
     * 创建举报记录
     */
    Report createReport(Long reporterId, ReportCreateDTO dto);
}
