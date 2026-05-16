package com.campus.treehole.service.impl;

import com.campus.treehole.entity.Report;
import com.campus.treehole.mapper.ReportMapper;
import com.campus.treehole.model.dto.ReportCreateDTO;
import com.campus.treehole.service.ReportService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 举报服务实现类
 */
@Service
public class ReportServiceImpl implements ReportService {

    @org.springframework.beans.factory.annotation.Autowired
    private ReportMapper reportMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Report createReport(Long reporterId, ReportCreateDTO dto) {
        Report report = new Report();
        report.setReporterId(reporterId);
        report.setTargetType(dto.getTargetType());
        report.setTargetId(dto.getTargetId());
        report.setReason(dto.getReason());
        report.setDescription(dto.getDescription());
        report.setStatus(0); // 待处理
        // *** 核心业务逻辑：内容审核报告 ***
        // 生成的举报处于待处理状态(0)，由后台管理员后续在 Admin 端审理并做出相应屏蔽措施
        report.setStatus(0); // 待处理
        
        reportMapper.insert(report);
        return report;
    }
}
