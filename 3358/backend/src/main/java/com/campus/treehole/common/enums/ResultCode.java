package com.campus.treehole.common.enums;

/**
 * 业务状态码枚举
 * 约定：
 *   2xx - 成功
 *   4xx - 客户端错误（参数校验、权限等）
 *   5xx - 服务端错误
 *   业务错误码从 1000 开始
 */
public enum ResultCode {

    // -- 通用成功 --
    SUCCESS(200, "操作成功"),

    // -- 客户端错误 --
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未登录，请先登录"),
    FORBIDDEN(403, "无权限访问"),
    NOT_FOUND(404, "资源不存在"),
    METHOD_NOT_ALLOWED(405, "请求方法不支持"),

    // -- 服务器错误 --
    INTERNAL_ERROR(500, "服务器内部错误"),

    // -- 业务错误（1000+）--
    USER_NOT_FOUND(1001, "用户不存在"),
    USER_BANNED(1002, "账号已被封禁"),
    USER_ALREADY_EXISTS(1003, "用户已存在"),
    PASSWORD_ERROR(1004, "密码错误"),
    TOKEN_INVALID(1005, "登录凭证无效或已过期，请重新登录"),
    TOKEN_EXPIRED(1006, "登录已过期，请重新登录"),

    POST_NOT_FOUND(2001, "帖子不存在"),
    POST_DELETED(2002, "帖子已被删除"),
    POST_NO_PERMISSION(2003, "无权操作此帖子"),
    POST_CONTENT_EMPTY(2004, "帖子内容不能为空"),

    COMMENT_NOT_FOUND(3001, "评论不存在"),
    COMMENT_NO_PERMISSION(3002, "无权删除此评论"),

    REPORT_ALREADY_EXISTS(4001, "您已举报过此内容，请勿重复举报"),
    REPORT_NOT_FOUND(4002, "举报记录不存在"),

    MESSAGE_NOT_FOUND(5001, "私信不存在"),
    MESSAGE_CANNOT_SEND_SELF(5002, "不能给自己发送私信"),

    ADMIN_NOT_FOUND(6001, "管理员账号不存在"),
    ADMIN_PASSWORD_ERROR(6002, "管理员密码错误");

    /** 业务状态码 */
    private final Integer code;

    /** 提示信息 */
    private final String message;

    ResultCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
