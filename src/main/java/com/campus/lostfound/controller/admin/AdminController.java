package com.campus.lostfound.controller.admin;

import com.campus.lostfound.common.Result;
import com.campus.lostfound.service.admin.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    /**
     * 管理员登录
     */
    @PostMapping("/login")
    public Result<?> login(@RequestBody LoginRequest request) {
        Object data = adminService.login(request.getUsername(), request.getPassword());
        return Result.success("登录成功", data);
    }

    /**
     * 获取当前管理员信息
     */
    @GetMapping("/info")
    public Result<?> info(HttpServletRequest request) {
        Long adminId = (Long) request.getAttribute("adminId");
        String adminUsername = (String) request.getAttribute("adminUsername");

        java.util.Map<String, Object> info = new java.util.HashMap<>();
        info.put("id", adminId);
        info.put("username", adminUsername);
        info.put("role", "admin");
        return Result.success(info);
    }

    public static class LoginRequest {
        private String username;
        private String password;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}