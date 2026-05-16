package com.campus.treehole.exception;

import com.campus.treehole.common.Result;
import com.campus.treehole.common.enums.ResultCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 全局异常处理器
 * 统一捕获所有异常，转换为标准返回格式，避免接口抛出原始 Exception 信息
 *
 * 处理顺序（从具体到通用）：
 * 1. BusinessException   - 业务逻辑异常（自定义）
 * 2. MethodArgumentNotValidException - 参数校验失败异常（@Valid）
 * 3. IllegalArgumentException       - 非法参数异常
 * 4. NoHandlerFoundException         - 404 路由不存在
 * 5. Exception                       - 兜底，所有未捕获异常
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理业务异常（BusinessException）
     * 由 Service/Controller 主动抛出，对用户友好
     */
    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(HttpStatus.OK)
    public Result<Void> handleBusinessException(BusinessException e) {
        // 业务异常记录 WARN 级别日志
        log.warn("业务异常: code={}, message={}", e.getCode(), e.getMessage());
        return Result.failure(e.getCode(), e.getMessage());
    }

    /**
     * 处理参数校验失败（@Valid 注解）
     * MethodArgumentNotValidException 在参数绑定失败时触发
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.OK)
    public Result<Void> handleValidationException(MethodArgumentNotValidException e) {
        // 收集所有字段校验失败的错误信息
        List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();
        String errorMessage = fieldErrors.stream()
                .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
                .collect(Collectors.joining("；"));

        log.warn("参数校验失败: {}", errorMessage);
        return Result.failure(ResultCode.BAD_REQUEST.getCode(), "参数校验失败：" + errorMessage);
    }

    /**
     * 处理非法参数异常
     */
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.OK)
    public Result<Void> handleIllegalArgumentException(IllegalArgumentException e) {
        log.warn("非法参数: {}", e.getMessage());
        return Result.failure(ResultCode.BAD_REQUEST.getCode(), e.getMessage());
    }

    /**
     * 处理 404 路由不存在
     */
    @ExceptionHandler(NoHandlerFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Result<Void> handleNotFoundException(NoHandlerFoundException e) {
        log.warn("路由不存在: {} {}", e.getHttpMethod(), e.getRequestURL());
        return Result.failure(ResultCode.NOT_FOUND);
    }

    /**
     * 兜底异常处理（所有未被上述处理器捕获的异常）
     * 记录 ERROR 级别日志，不向前端暴露内部错误详情
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Result<Void> handleGenericException(Exception e) {
        // 服务器内部错误记录完整堆栈，便于排查
        log.error("服务器内部错误: {}", e.getMessage(), e);
        return Result.failure(ResultCode.INTERNAL_ERROR);
    }
}
