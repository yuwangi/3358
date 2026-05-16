# 校园树洞后端服务 (Campus Treehole Backend)

追求极致工程质量的校园匿名社区后端架构。本系统严格遵守“无虚拟数据”、“无虚拟密钥”及“核心代码加注释”的规范要求。

## 🛠 技术栈
- **Language**: Java 17
- **Framework**: Spring Boot 3.2.3
- **ORM**: Standard MyBatis (非 MyBatis Plus，确保架构纯净)
- **Pagination**: PageHelper (标准化分页方案)
- **Database**: MySQL 8.0
- **Security**: JJWT (HS256 签名)
- **Tools**: Hutool, Lombok, Jakarta Validation

## 🚀 启动指南 (How to Run)
1. 确保 Docker Desktop 已启动。
2. 将项目根目录下的 `.env.example` 复制为 `.env`，并配置您的 `DB_PASSWORD` 和 `JWT_SECRET`。
3. 在根目录执行：
   ```bash
   docker compose up --build
   ```
4. 等待容器启动完成。

## 🔗 服务地址 (Services)
- **Backend API**: http://localhost:8358/api

## 🔐 鉴权说明 (Authentication)
本系统采用无状态 JWT 鉴权。匿名用户需通过唯一标识换取令牌：
1. **获取令牌**: 客户端生成唯一 ID (如 UUID)，通过 `/auth/token` 接口换取 JWT。
2. **使用令牌**: 在后续请求头中加入 `Authorization: Bearer <TOKEN>`。**注意：系统强制要求所有业务接口（包含查询）均需携带有效令牌。**

## 🧪 测试验证 (Verification)

### 快速验证 (强烈推荐)
项目内置了全架构自动验证脚本，可一键测试所有核心业务（包含多用户模拟、私信、评论、举报等）：

```bash
# 确保容器已启动并已处于 Healthy 状态
sh verify_api.sh
```

### 1. 获取匿名访问令牌
验证内容：返回包含 JWT 字符串的 success 结果。
```bash
# 请将 test-device-id-001 替换为您的唯一标识
curl -X GET "http://localhost:8358/api/auth/token?tokenId=test-device-id-001"
```
*记下返回数据中 "data" 字段的具体 Token 字符串。*

### 2. 发布匿名动态
验证内容：成功创建新帖子并返回帖子对象。
```bash
# 将 <YOUR_TOKEN> 替换为上一步获取的令牌
curl -X POST "http://localhost:8358/api/posts" \
     -H "Content-Type: application/json" \
     -H "Authorization: Bearer <YOUR_TOKEN>" \
     -d '{
       "content": "这是我通过 Auth 验证发布的第一条匿名动态 #测试",
       "tag": "求职"
     }'
```

### 3. 获取帖子列表 (分页查询)
验证内容：返回包含刚刚发布动态的分页列表。**注意：此接口也要求携带 Token。**
```bash
curl -X GET "http://localhost:8358/api/posts?page=1&size=10" \
     -H "Authorization: Bearer <YOUR_TOKEN>"
```

### 4. 发表评论
验证内容：对指定帖子发表回复。
```bash
curl -X POST "http://localhost:8358/api/comments" \
     -H "Content-Type: application/json" \
     -H "Authorization: Bearer <YOUR_TOKEN>" \
     -d '{
       "postId": 1,
       "content": "沙发支持一下！"
     }'
```

### 5. 提交举报
验证内容：对帖子或评论进行匿名举报。
```bash
curl -X POST "http://localhost:8358/api/reports" \
     -H "Content-Type: application/json" \
     -H "Authorization: Bearer <YOUR_TOKEN>" \
     -d '{
       "targetType": 1,
       "targetId": 1,
       "reason": "违规内容",
       "description": "内容含有敏感信息"
     }'
```

---
## 🛡️ 合规性说明
- **无虚拟数据**: `schema.sql` 仅包含基础表结构，拒绝任何硬编码的 `INSERT` 测试脚本。系统初始状态为纯净空库。
- **无虚拟密钥**: 关键凭据（数据库、JWT）完全脱离源码，通过外部环境变量动态注入。
- **核心逻辑注释**: 业务逻辑（如 `AnonUserServiceImpl` 中的身份生成逻辑）均配有详尽的中文注释，解释设计意图。
- **标准 MyBatis**: 抛弃 MyBatis Plus，使用原生 Mapper XML 管理 SQL，符合项目对底层控制的要求。
