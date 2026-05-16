package com.campus.treehole.service;

import com.campus.treehole.entity.AnonUser;

/**
 * 匿名用户服务接口
 */
public interface AnonUserService {
    
    /**
     * 获取或创建匿名用户（基于 TokenID）
     */
    AnonUser getOrCreateAnonUser(String tokenId);
}
