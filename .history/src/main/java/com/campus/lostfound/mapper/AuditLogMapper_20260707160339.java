/*
 * @Author: error: error: git config user.name & please set dead value or install git && error: git config user.email & please set dead value or install git & please set dead value or install git
 * @Date: 2026-07-06 16:45:57
 * @LastEditors: error: error: git config user.name & please set dead value or install git && error: git config user.email & please set dead value or install git & please set dead value or install git
 * @LastEditTime: 2026-07-07 16:03:38
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\mapper\AuditLogMapper.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
package com.campus.lostfound.mapper;

import com.campus.lostfound.entity.AuditLog;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface AuditLogMapper {
    int insert(AuditLog log);
    List<AuditLog> selectByAdmin(@Param("adminId") Long adminId, @Param("offset") int offset, @Param("limit") int limit);
    long countByAdmin(Long adminId);
}