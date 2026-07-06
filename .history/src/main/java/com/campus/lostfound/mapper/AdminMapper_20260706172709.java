package com.campus.lostfound.mapper;

import com.campus.lostfound.entity.Admin;

public interface AdminMapper {
    Admin selectByUsername(String username);
    Admin selectById(Long id);
    int updateLastLogin(Long id);
}