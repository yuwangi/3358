-- ============================================================
-- 校园树洞数据库初始化脚本
-- 字符集: utf8mb4，排序规则: utf8mb4_unicode_ci
-- 确保所有中文内容正常存储，彻底避免乱码问题
-- ============================================================

-- 创建数据库（若不存在则创建）
CREATE DATABASE IF NOT EXISTS treehole
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE treehole;

-- ============================================================
-- 1. 管理员表 (admin)
--    说明：存储树洞平台管理员账号信息，与业务用户表分离
-- ============================================================
CREATE TABLE IF NOT EXISTS `admin` (
    `id`          BIGINT UNSIGNED  NOT NULL AUTO_INCREMENT   COMMENT '管理员主键 ID',
    `username`    VARCHAR(50)      NOT NULL                  COMMENT '登录账号（唯一）',
    `password`    VARCHAR(255)     NOT NULL                  COMMENT '密码（BCrypt 哈希存储）',
    `nickname`    VARCHAR(50)      NOT NULL DEFAULT '管理员' COMMENT '管理员昵称',
    `email`       VARCHAR(100)                               COMMENT '联系邮箱',
    `role`        TINYINT UNSIGNED NOT NULL DEFAULT 1        COMMENT '角色等级：1=普通管理员，2=超级管理员',
    `status`      TINYINT UNSIGNED NOT NULL DEFAULT 1        COMMENT '账号状态：0=禁用，1=正常',
    `last_login`  DATETIME                                   COMMENT '最后登录时间',
    `created_at`  DATETIME         NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at`  DATETIME         NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`),
    KEY `idx_status` (`status`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci
  COMMENT = '管理员账号表';

-- ============================================================
-- 2. 匿名用户表 (anon_user)
--    说明：注册用户匿名身份，系统随机生成昵称（如"匿名小熊"），
--          密码 BCrypt 哈希存储，不存储明文
-- ============================================================
CREATE TABLE IF NOT EXISTS `anon_user` (
    `id`              BIGINT UNSIGNED  NOT NULL AUTO_INCREMENT  COMMENT '用户主键 ID',
    `token_id`        VARCHAR(64)      NOT NULL                 COMMENT '匿名令牌标识（UUID，前端本地持久化）',
    `nickname`        VARCHAR(50)      NOT NULL                 COMMENT '系统随机分配的匿名昵称（如：匿名小熊）',
    `avatar_index`    TINYINT UNSIGNED NOT NULL DEFAULT 0       COMMENT '头像编号（对应前端本地资源，0~19）',
    `password`        VARCHAR(255)                              COMMENT '密码哈希（可选注册，匿名时为 NULL）',
    `status`          TINYINT UNSIGNED NOT NULL DEFAULT 1       COMMENT '账号状态：0=封禁，1=正常',
    `ban_reason`      VARCHAR(255)                              COMMENT '封号原因（仅封禁时有值）',
    `ban_expired_at`  DATETIME                                  COMMENT '封号截止时间（NULL 表示永久封禁）',
    `post_count`      INT UNSIGNED     NOT NULL DEFAULT 0       COMMENT '发帖总数',
    `comment_count`   INT UNSIGNED     NOT NULL DEFAULT 0       COMMENT '评论总数',
    `created_at`      DATETIME         NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
    `updated_at`      DATETIME         NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_token_id` (`token_id`),
    KEY `idx_status` (`status`),
    KEY `idx_created_at` (`created_at`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci
  COMMENT = '匿名用户表';

-- ============================================================
-- 3. 动态表（帖子表）(post)
--    说明：树洞核心业务表，记录用户发布的匿名帖子
-- ============================================================
CREATE TABLE IF NOT EXISTS `post` (
    `id`           BIGINT UNSIGNED  NOT NULL AUTO_INCREMENT   COMMENT '帖子主键 ID',
    `user_id`      BIGINT UNSIGNED  NOT NULL                  COMMENT '发帖用户 ID（关联 anon_user.id）',
    `title`        VARCHAR(100)                               COMMENT '帖子标题（可选，最多100字）',
    `content`      TEXT             NOT NULL                  COMMENT '帖子正文内容',
    `tag`          VARCHAR(50)                                COMMENT '标签分类（如：感情、学业、求助、爆料）',
    `image_urls`   JSON                                       COMMENT '图片地址列表（JSON 数组，最多9张）',
    `like_count`   INT UNSIGNED     NOT NULL DEFAULT 0        COMMENT '点赞数',
    `comment_count` INT UNSIGNED    NOT NULL DEFAULT 0        COMMENT '评论数',
    `view_count`   INT UNSIGNED     NOT NULL DEFAULT 0        COMMENT '浏览数',
    `status`       TINYINT UNSIGNED NOT NULL DEFAULT 1        COMMENT '帖子状态：0=已删除，1=正常，2=审核中，3=违规屏蔽',
    `is_top`       TINYINT UNSIGNED NOT NULL DEFAULT 0        COMMENT '是否置顶：0=否，1=是',
    `created_at`   DATETIME         NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '发布时间',
    `updated_at`   DATETIME         NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted_at`   DATETIME                                   COMMENT '软删除时间（逻辑删除）',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_status` (`status`),
    KEY `idx_tag` (`tag`),
    KEY `idx_created_at` (`created_at` DESC),
    KEY `idx_is_top` (`is_top`),
    CONSTRAINT `fk_post_user` FOREIGN KEY (`user_id`) REFERENCES `anon_user` (`id`) ON DELETE CASCADE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci
  COMMENT = '动态帖子表';

-- ============================================================
-- 4. 评论表 (comment)
--    说明：支持二级评论（parent_id = 0 为一级，否则为回复）
-- ============================================================
CREATE TABLE IF NOT EXISTS `comment` (
    `id`          BIGINT UNSIGNED  NOT NULL AUTO_INCREMENT   COMMENT '评论主键 ID',
    `post_id`     BIGINT UNSIGNED  NOT NULL                  COMMENT '所属帖子 ID（关联 post.id）',
    `user_id`     BIGINT UNSIGNED  NOT NULL                  COMMENT '评论用户 ID（关联 anon_user.id）',
    `parent_id`   BIGINT UNSIGNED  NOT NULL DEFAULT 0        COMMENT '父评论 ID（0 表示一级评论，非0表示回复）',
    `reply_to_id` BIGINT UNSIGNED                            COMMENT '被回复的评论 ID（用于楼中楼展示）',
    `content`     TEXT             NOT NULL                  COMMENT '评论内容',
    `like_count`  INT UNSIGNED     NOT NULL DEFAULT 0        COMMENT '点赞数',
    `status`      TINYINT UNSIGNED NOT NULL DEFAULT 1        COMMENT '状态：0=已删除，1=正常，2=违规屏蔽',
    `created_at`  DATETIME         NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '评论时间',
    `updated_at`  DATETIME         NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted_at`  DATETIME                                   COMMENT '软删除时间',
    PRIMARY KEY (`id`),
    KEY `idx_post_id` (`post_id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_parent_id` (`parent_id`),
    KEY `idx_status` (`status`),
    KEY `idx_created_at` (`created_at` DESC),
    CONSTRAINT `fk_comment_post` FOREIGN KEY (`post_id`) REFERENCES `post` (`id`) ON DELETE CASCADE,
    CONSTRAINT `fk_comment_user` FOREIGN KEY (`user_id`) REFERENCES `anon_user` (`id`) ON DELETE CASCADE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci
  COMMENT = '评论表（支持二级评论）';

-- ============================================================
-- 5. 举报表 (report)
--    说明：用户对帖子或评论进行举报，管理员审核处理
-- ============================================================
CREATE TABLE IF NOT EXISTS `report` (
    `id`           BIGINT UNSIGNED  NOT NULL AUTO_INCREMENT   COMMENT '举报记录主键 ID',
    `reporter_id`  BIGINT UNSIGNED  NOT NULL                  COMMENT '举报人用户 ID（关联 anon_user.id）',
    `target_type`  TINYINT UNSIGNED NOT NULL                  COMMENT '举报目标类型：1=帖子，2=评论',
    `target_id`    BIGINT UNSIGNED  NOT NULL                  COMMENT '被举报内容 ID（post.id 或 comment.id）',
    `reason`       VARCHAR(100)     NOT NULL                  COMMENT '举报原因（如：违规内容、广告垃圾、人身攻击）',
    `description`  VARCHAR(500)                               COMMENT '补充说明（可选，最多500字）',
    `status`       TINYINT UNSIGNED NOT NULL DEFAULT 0        COMMENT '处理状态：0=待处理，1=已处理-违规，2=已处理-无问题，3=已忽略',
    `handled_by`   BIGINT UNSIGNED                            COMMENT '处理管理员 ID（关联 admin.id）',
    `handle_note`  VARCHAR(255)                               COMMENT '管理员处理备注',
    `handled_at`   DATETIME                                   COMMENT '处理时间',
    `created_at`   DATETIME         NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '举报时间',
    PRIMARY KEY (`id`),
    KEY `idx_reporter_id` (`reporter_id`),
    KEY `idx_target` (`target_type`, `target_id`),
    KEY `idx_status` (`status`),
    KEY `idx_created_at` (`created_at` DESC),
    CONSTRAINT `fk_report_reporter` FOREIGN KEY (`reporter_id`) REFERENCES `anon_user` (`id`) ON DELETE CASCADE,
    CONSTRAINT `fk_report_handler`  FOREIGN KEY (`handled_by`) REFERENCES `admin` (`id`) ON DELETE SET NULL
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci
  COMMENT = '举报记录表';

-- ============================================================
-- 6. 私信表 (message)
--    说明：匿名用户之间一对一私信，支持已读状态
-- ============================================================
CREATE TABLE IF NOT EXISTS `message` (
    `id`          BIGINT UNSIGNED  NOT NULL AUTO_INCREMENT   COMMENT '私信主键 ID',
    `sender_id`   BIGINT UNSIGNED  NOT NULL                  COMMENT '发送方用户 ID（关联 anon_user.id）',
    `receiver_id` BIGINT UNSIGNED  NOT NULL                  COMMENT '接收方用户 ID（关联 anon_user.id）',
    `content`     TEXT             NOT NULL                  COMMENT '私信正文内容',
    `is_read`     TINYINT UNSIGNED NOT NULL DEFAULT 0        COMMENT '是否已读：0=未读，1=已读',
    `read_at`     DATETIME                                   COMMENT '阅读时间',
    `status`      TINYINT UNSIGNED NOT NULL DEFAULT 1        COMMENT '消息状态：0=已撤回，1=正常',
    `created_at`  DATETIME         NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '发送时间',
    PRIMARY KEY (`id`),
    KEY `idx_sender_id` (`sender_id`),
    KEY `idx_receiver_id` (`receiver_id`),
    KEY `idx_conversation` (`sender_id`, `receiver_id`),
    KEY `idx_is_read` (`receiver_id`, `is_read`),
    KEY `idx_created_at` (`created_at` DESC),
    CONSTRAINT `fk_msg_sender`   FOREIGN KEY (`sender_id`)   REFERENCES `anon_user` (`id`) ON DELETE CASCADE,
    CONSTRAINT `fk_msg_receiver` FOREIGN KEY (`receiver_id`) REFERENCES `anon_user` (`id`) ON DELETE CASCADE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci
  COMMENT = '私信表（一对一匿名通信）';
