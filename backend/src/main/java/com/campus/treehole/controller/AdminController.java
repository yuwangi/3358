package com.campus.treehole.controller;

import com.campus.treehole.common.Result;
import com.campus.treehole.model.dto.LoginDTO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

/**
 * 管理员控制器
 * 核心逻辑：
 * 1. 提供管理员登录接口，生成管理端专属 Token
 * 2. 提供敏感内容（帖子、评论）的审核与管理接口
 * 3. 注意：出于安全考虑，管理端接口建议在 WebConfig 中配置 IP 白名单或独立的鉴权机制
 */
@RestController
@RequestMapping("/admin")
public class AdminController {

    /**
     * 管理员登录
     * 校验用户名密码，返回 JWT 签名令牌
     */
    @PostMapping("/login")
    public Result<String> login(@RequestBody @Valid LoginDTO loginDTO) {
        // TODO: 校验 admin 表数据并返回 Token
        // 示例：String token = jwtUtils.createToken(adminId);
        return Result.success("admin-token-placeholder");
    }

    /**
     * 管理员管理：封禁/解封用户
     * 核心逻辑：根据举报及核实情况，修改 anon_user 表的 status
     */
    @PutMapping("/users/{id}/status")
    public Result<Void> updateUserStatus(@PathVariable Long id, @RequestParam Integer status) {
        // TODO: 调用 AdminService 更新状态
        return Result.success();
    }

    /**
     * 内容管理：下架违规动态
     */
    @DeleteMapping("/posts/{id}")
    public Result<Void> deletePost(@PathVariable Long id) {
        // TODO: 逻辑删除或状态屏蔽
        return Result.success();
    }
}
