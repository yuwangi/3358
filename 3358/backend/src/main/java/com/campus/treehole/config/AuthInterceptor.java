package com.campus.treehole.config;

import com.campus.treehole.common.utils.AuthContext;
import com.campus.treehole.common.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 鉴权拦截器
 * 核心逻辑：
 * 1. 拦截所有请求，从请求头 "Authorization" 中读取 Bearer Token
 * 2. 如果存在 Token，尝试通过 JwtUtils 解析出用户 ID
 * 3. 将解析出的用户 ID 存入 AuthContext
 * 4. 注意：此处仅做解析，具体接口是否需要登录由权限控制逻辑决定
 */
@Slf4j
@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtUtils jwtUtils;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String token = request.getHeader("Authorization");
        
        // 解析 Bearer Token
        if (StringUtils.hasText(token) && token.startsWith("Bearer ")) {
            token = token.substring(7);
            try {
                Long userId = jwtUtils.getUserIdFromToken(token);
                AuthContext.setCurrentUserId(userId);
                log.debug("Found authenticated user: {}", userId);
            } catch (Exception e) {
                log.warn("Invalid token provided: {}", e.getMessage());
                // 仅记录警告，不拦截。后续业务逻辑中检查 AuthContext 是否为空来判断权限。
            }
        }
        
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        // 请求结束，清除上下文，防止内存泄漏
        AuthContext.remove();
    }
}
