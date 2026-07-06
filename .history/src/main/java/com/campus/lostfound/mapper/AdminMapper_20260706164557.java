package com.campus.lostfound.mapper;

import com.campus.lostfound.entity.Admin;
import com.campus.lostfound.entity.AuditLog;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface AdminMapper {
    Admin selectByUsername(String username);
    Admin selectById(Long id);
    int updateLastLogin(Long id);
}

public interface AuditLogMapper {
    int insert(AuditLog log);
    List<AuditLog> selectByAdmin(Long adminId);
}