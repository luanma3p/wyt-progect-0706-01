package com.campus.lostfound.mapper;

import com.campus.lostfound.entity.AuditLog;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface AuditLogMapper {
    int insert(AuditLog log);
    List<AuditLog> selectByAdmin(@Param("adminId") Long adminId, @Param("offset") int offset, @Param("limit") int limit);
    long countByAdmin(Long adminId);
}