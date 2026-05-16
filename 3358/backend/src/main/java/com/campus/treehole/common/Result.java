package com.campus.treehole.common;

import com.campus.treehole.common.enums.ResultCode;
import lombok.Data;

/**
 * 接口统一返回格式
 * 所有接口返回值均封装为此格式：
 * {
 *   "code": 200,
 *   "message": "操作成功",
 *   "data": {}
 * }
 */
@Data
public class Result<T> {

    /** 业务状态码（非 HTTP 状态码） */
    private Integer code;

    /** 提示信息 */
    private String message;

    /** 响应数据（泛型） */
    private T data;

    // ----------------------------------------------------------------
    // 私有构造，通过静态工厂方法创建
    // ----------------------------------------------------------------

    private Result(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    // ----------------------------------------------------------------
    // 成功响应
    // ----------------------------------------------------------------

    /**
     * 成功且无数据
     */
    public static <T> Result<T> success() {
        return new Result<>(ResultCode.SUCCESS.getCode(), ResultCode.SUCCESS.getMessage(), null);
    }

    /**
     * 成功且携带数据
     */
    public static <T> Result<T> success(T data) {
        return new Result<>(ResultCode.SUCCESS.getCode(), ResultCode.SUCCESS.getMessage(), data);
    }

    /**
     * 成功且自定义消息
     */
    public static <T> Result<T> success(String message, T data) {
        return new Result<>(ResultCode.SUCCESS.getCode(), message, data);
    }

    // ----------------------------------------------------------------
    // 失败响应
    // ----------------------------------------------------------------

    /**
     * 失败（通用）
     */
    public static <T> Result<T> failure(String message) {
        return new Result<>(ResultCode.INTERNAL_ERROR.getCode(), message, null);
    }

    /**
     * 失败（自定义状态码）
     */
    public static <T> Result<T> failure(Integer code, String message) {
        return new Result<>(code, message, null);
    }

    /**
     * 失败（通过枚举）
     */
    public static <T> Result<T> failure(ResultCode resultCode) {
        return new Result<>(resultCode.getCode(), resultCode.getMessage(), null);
    }
}
