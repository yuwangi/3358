package com.campus.treehole.exception;

import com.campus.treehole.common.enums.ResultCode;
import lombok.Getter;

/**
 * 业务异常类
 * 所有业务逻辑异常应抛出此类，由全局异常处理器统一捕获并返回标准格式
 */
@Getter
public class BusinessException extends RuntimeException {

    /** 业务状态码 */
    private final Integer code;

    /**
     * 通过枚举创建业务异常（推荐）
     */
    public BusinessException(ResultCode resultCode) {
        super(resultCode.getMessage());
        this.code = resultCode.getCode();
    }

    /**
     * 自定义消息的业务异常
     */
    public BusinessException(ResultCode resultCode, String message) {
        super(message);
        this.code = resultCode.getCode();
    }

    /**
     * 完全自定义的业务异常
     */
    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
    }
}
