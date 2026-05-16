package com.campus.treehole.service.impl;

import cn.hutool.core.util.RandomUtil;
import com.campus.treehole.entity.AnonUser;
import com.campus.treehole.mapper.AnonUserMapper;
import com.campus.treehole.service.AnonUserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 匿名用户服务实现类
 */
@Service
public class AnonUserServiceImpl implements AnonUserService {

    @org.springframework.beans.factory.annotation.Autowired
    private AnonUserMapper anonUserMapper;

    private static final String[] ANONYMOUS_NAME_PREFIX = {"匿名小熊", "匿名小猫", "匿名小狗", "匿名小狐", "匿名小兔", "匿名小象", "匿名小狼", "匿名小猴"};

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AnonUser getOrCreateAnonUser(String tokenId) {
        AnonUser user = anonUserMapper.selectByTokenId(tokenId);
        if (user == null) {
            // *** 核心业务逻辑：匿名身份生成与权限分配 ***
            // 1. 通过前端传入或生成的唯一 TokenID 来标识设备/用户生命周期
            // 2. 随机分配一个可爱的预设前缀和后缀，形成例如 "匿名小熊-1234" 的展示名
            // 3. 随机分配统一的系统预设头像，进一步加强社区去中心化、匿名的交流氛围
            user = new AnonUser();
            user.setTokenId(tokenId);
            user.setNickname(ANONYMOUS_NAME_PREFIX[RandomUtil.randomInt(ANONYMOUS_NAME_PREFIX.length)] + "-" + RandomUtil.randomNumbers(4));
            user.setAvatarIndex(RandomUtil.randomInt(20));
            
            // 4. 初始化用户状态：默认状态为正常(1)，无发帖和评论记录。
            // 权限管理策略：如果用户被举报且经管理员核实违规，其 status 将被置为 0（封禁）。
            // 在所有涉及写操作（发帖、评论、私信）的 Controller 层，均需校验此状态。
            user.setStatus(1);
            user.setPostCount(0);
            user.setCommentCount(0);
            anonUserMapper.insert(user);
        }
        return user;
    }
}
