package com.campus.treehole.mapper;

import com.campus.treehole.entity.Report;
import org.apache.ibatis.annotations.Mapper;

/**
 * 举报 Mapper 接口
 */
@Mapper
public interface ReportMapper {
    @org.apache.ibatis.annotations.Insert("INSERT INTO report (reporter_id, target_type, target_id, reason, description, status, created_at) " +
            "VALUES (#{reporterId}, #{targetType}, #{targetId}, #{reason}, #{description}, #{status}, NOW())")
    @org.apache.ibatis.annotations.Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Report report);
}
