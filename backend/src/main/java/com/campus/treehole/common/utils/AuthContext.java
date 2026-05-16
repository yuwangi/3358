package com.campus.treehole.common.utils;

/**
 * 用户上下文工具类
 * 利用 ThreadLocal 在当前线程中存储用户信息，方便在 Controller、Service 中获取
 * 核心逻辑：
 * 1. 拦截器解析 Token 后通过 setCurrentUserId 存入
 * 2. 这里的生命周期伴随请求结束需要 remove，防止内存泄漏和信息污染
 */
public class AuthContext {

    private static final ThreadLocal<Long> USER_ID_HOLDER = new ThreadLocal<>();

    /**
     * 设置当前用户 ID
     */
    public static void setCurrentUserId(Long userId) {
        USER_ID_HOLDER.set(userId);
    }

    /**
     * 获取当前用户 ID
     */
    public static Long getCurrentUserId() {
        return USER_ID_HOLDER.get();
    }

    /**
     * 清除当前用户 ID
     */
    public static void remove() {
        USER_ID_HOLDER.remove();
    }
}
