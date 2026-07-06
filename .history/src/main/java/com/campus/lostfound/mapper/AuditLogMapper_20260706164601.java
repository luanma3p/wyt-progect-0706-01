package com.campus.lostfound.mapper;

import com.campus.lostfound.entity.AuditLog;
import java.util.List;

public interface AuditLogMapper {
    int insert(AuditLog log);
    List<AuditLog> selectByAdmin(Long adminId);
}