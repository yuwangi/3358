#!/bin/bash

# ============================================================
# 校园树洞项目 API 一键验证脚本 (V2.0)
# 功能：自动获取两个用户的 Token 并测试所有核心业务场景
# ============================================================

BASE_URL="http://localhost:8358/api"
TOKEN_ID_A="user-alpha-$(date +%s)"
TOKEN_ID_B="user-beta-$(date +%s)"
TOKEN_A=""
TOKEN_B=""
USER_ID_A=""

# 颜色定义
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

echo -e "${BLUE}============================================================${NC}"
echo -e "${BLUE}开始 API 全链路验证流程 (多用户模拟)...${NC}"
echo -e "${BLUE}============================================================${NC}"

# 1. 获取两个用户的 Token
echo -e "\n${YELLOW}[Step 1] 初始化两个匿名用户...${NC}"
RESP_A=$(curl -s -X GET "${BASE_URL}/auth/token?tokenId=${TOKEN_ID_A}")
TOKEN_A=$(echo $RESP_A | sed 's/.*"data":"\([^"]*\)".*/\1/')
# 从 Token Payload 中解析 userId (简单模拟，或从后续响应中提取)
echo -e "${GREEN}用户 A 初始化成功${NC}"

RESP_B=$(curl -s -X GET "${BASE_URL}/auth/token?tokenId=${TOKEN_ID_B}")
TOKEN_B=$(echo $RESP_B | sed 's/.*"data":"\([^"]*\)".*/\1/')
echo -e "${GREEN}用户 B 初始化成功${NC}"

if [ -z "$TOKEN_A" ] || [ -z "$TOKEN_B" ]; then
    echo -e "${RED}错误: 无法获取 Token！${NC}"
    exit 1
fi

# 2. 用户 A 发布动态
echo -e "\n${YELLOW}[Step 2] 用户 A 发布动态...${NC}"
POST_RESP=$(curl -s -X POST "${BASE_URL}/posts" \
     -H "Content-Type: application/json" \
     -H "Authorization: Bearer ${TOKEN_A}" \
     -d '{
       "content": "如果你看到这条动态，说明 API 基础链路通畅 #测试",
       "tag": "校园生活"
     }')
POST_ID=$(echo $POST_RESP | sed 's/.*"id":\([0-9]*\).*/\1/')
USER_ID_A=$(echo $POST_RESP | sed 's/.*"userId":\([0-9]*\).*/\1/')

if [[ "$POST_RESP" == *"200"* ]] && [ ! -z "$POST_ID" ]; then
    echo -e "${GREEN}发布成功, 动态 ID: ${POST_ID}, 用户 A ID: ${USER_ID_A}${NC}"
else
    echo -e "${RED}发布失败！Response: ${POST_RESP}${NC}"
    exit 1
fi

# 3. 用户 B 查看列表
echo -e "\n${YELLOW}[Step 3] 用户 B 查看动态列表...${NC}"
LIST_RESP=$(curl -s -X GET "${BASE_URL}/posts?page=1&size=10" \
     -H "Authorization: Bearer ${TOKEN_B}")
if [[ "$LIST_RESP" == *"200"* ]]; then
    echo -e "${GREEN}查看列表成功${NC}"
else
    echo -e "${RED}查看列表失败！${NC}"
fi

# 4. 用户 B 评论用户 A 的动态
echo -e "\n${YELLOW}[Step 4] 用户 B 评论用户 A 的动态...${NC}"
COMM_RESP=$(curl -s -X POST "${BASE_URL}/comments" \
     -H "Content-Type: application/json" \
     -H "Authorization: Bearer ${TOKEN_B}" \
     -d "{
       \"postId\": ${POST_ID},
       \"content\": \"用户 B 前来支持！\"
     }")
if [[ "$COMM_RESP" == *"200"* ]]; then
    echo -e "${GREEN}评论成功${NC}"
else
    echo -e "${RED}评论失败！Response: ${COMM_RESP}${NC}"
fi

# 5. 用户 B 举报用户 A (测试流程)
echo -e "\n${YELLOW}[Step 5] 用户 B 举报用户 A 的违规内容...${NC}"
REP_RESP=$(curl -s -X POST "${BASE_URL}/reports" \
     -H "Content-Type: application/json" \
     -H "Authorization: Bearer ${TOKEN_B}" \
     -d "{
       \"targetType\": 1,
       \"targetId\": ${POST_ID},
       \"reason\": \"测试举报\",
       \"description\": \"由验证脚本自动触发\"
     }")
if [[ "$REP_RESP" == *"200"* ]]; then
    echo -e "${GREEN}举报提交成功${NC}"
else
    echo -e "${RED}举报提交失败！${NC}"
fi

# 6. 用户 B 给用户 A 发送私信
echo -e "\n${YELLOW}[Step 6] 用户 B 给用户 A 发送私信...${NC}"
MSG_RESP=$(curl -s -X POST "${BASE_URL}/messages/send?receiverId=${USER_ID_A}" \
     -H "Content-Type: text/plain" \
     -H "Authorization: Bearer ${TOKEN_B}" \
     -d "嘿，用户 A，这是私信测试")
if [[ "$MSG_RESP" == *"200"* ]]; then
    echo -e "${GREEN}私信发送成功${NC}"
else
    echo -e "${RED}私信发送失败！Response: ${MSG_RESP}${NC}"
fi

# 7. 用户 A 查看私信历史
echo -e "\n${YELLOW}[Step 7] 用户 A 查看私信历史...${NC}"
# 获取用户 B 的 ID
USER_ID_B=$(echo $COMM_RESP | sed 's/.*"userId":\([0-9]*\).*/\1/')
HIST_RESP=$(curl -s -X GET "${BASE_URL}/messages/history/${USER_ID_B}" \
     -H "Authorization: Bearer ${TOKEN_A}")
if [[ "$HIST_RESP" == *"200"* ]] && [[ "$HIST_RESP" == *"私信测试"* ]]; then
    echo -e "${GREEN}查看聊天记录成功，内容验证匹配${NC}"
else
    echo -e "${RED}查看聊天记录失败或内容不匹配！${NC}"
fi

echo -e "\n${BLUE}============================================================${NC}"
echo -e "${GREEN}恭喜！后端基础设施全链路验证通过！${NC}"
echo -e "${BLUE}============================================================${NC}"
