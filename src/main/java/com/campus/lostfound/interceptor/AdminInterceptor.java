package com.campus.lostfound.interceptor;

import com.campus.lostfound.common.Result;
import com.campus.lostfound.common.ResultCode;
import com.campus.lostfound.util.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AdminInterceptor implements HandlerInterceptor {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response,
                             Object handler) throws Exception {
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            response.setContentType("application/json;charset=UTF-8");
            response.setStatus(401);
            response.getWriter().write(
                    objectMapper.writeValueAsString(Result.error(ResultCode.UNAUTHORIZED)));
            return false;
        }

        String token = authHeader.substring(7);
        if (!JwtUtil.validateToken(token)) {
            response.setContentType("application/json;charset=UTF-8");
            response.setStatus(401);
            response.getWriter().write(
                    objectMapper.writeValueAsString(Result.error(ResultCode.UNAUTHORIZED)));
            return false;
        }

        String role = JwtUtil.getRole(token);
        if (!"admin".equals(role)) {
            response.setContentType("application/json;charset=UTF-8");
            response.setStatus(403);
            response.getWriter().write(
                    objectMapper.writeValueAsString(Result.error(ResultCode.FORBIDDEN)));
            return false;
        }

        request.setAttribute("adminId", JwtUtil.getUserId(token));
        request.setAttribute("adminUsername", JwtUtil.getUsername(token));
        return true;
    }
}