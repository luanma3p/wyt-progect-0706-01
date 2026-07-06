package com.campus.lostfound.service.admin;

import com.campus.lostfound.common.BusinessException;
import com.campus.lostfound.common.ResultCode;
import com.campus.lostfound.entity.Admin;
import com.campus.lostfound.mapper.AdminMapper;
import com.campus.lostfound.util.JwtUtil;
import com.campus.lostfound.util.PasswordUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class AdminService {

    @Autowired
    private AdminMapper adminMapper;

    public Object login(String username, String password) {
        Admin admin = adminMapper.selectByUsername(username);
        if (admin == null) {
            throw new BusinessException(ResultCode.USERNAME_OR_PASSWORD_ERROR);
        }
        if (!PasswordUtil.matches(password, admin.getPassword())) {
            throw new BusinessException(ResultCode.USERNAME_OR_PASSWORD_ERROR);
        }
        if (admin.getStatus() == 0) {
            throw new BusinessException(ResultCode.USER_DISABLED);
        }

        adminMapper.updateLastLogin(admin.getId());
        String token = JwtUtil.generateToken(admin.getId(), admin.getUsername(), "admin");

        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        result.put("admin", convertToVO(admin));
        return result;
    }

    private Map<String, Object> convertToVO(Admin admin) {
        Map<String, Object> vo = new HashMap<>();
        vo.put("id", admin.getId());
        vo.put("username", admin.getUsername());
        vo.put("realName", admin.getRealName());
        vo.put("role", "admin");
        return vo;
    }
}