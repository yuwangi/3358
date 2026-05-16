package com.campus.treehole.controller;

import com.campus.treehole.common.Result;
import com.campus.treehole.common.utils.JwtUtils;
import com.campus.treehole.entity.AnonUser;
import com.campus.treehole.service.AnonUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 认证控制器
 * 提供匿名用户获取 Token 的能力
 */
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AnonUserService anonUserService;

    @Autowired
    private JwtUtils jwtUtils;

    /**
     * 获取匿名访问 Token
     * @param tokenId 客户端生成的唯一标识（如 UUID 或设备 ID）
     * @return JWT Token
     */
    @GetMapping("/token")
    public Result<String> getToken(@RequestParam String tokenId) {
        // 核心逻辑：
        // 1. 根据客户端传来的 tokenId 获取或创建匿名用户对象
        // 2. 基于用户主键 ID 生成 JWT Token，确保后续请求的真实性与归属性
        AnonUser user = anonUserService.getOrCreateAnonUser(tokenId);
        String token = jwtUtils.createToken(user.getId());
        return Result.success(token);
    }
}
