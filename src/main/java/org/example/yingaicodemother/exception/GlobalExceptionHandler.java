package org.example.yingaicodemother.exception;

import io.swagger.v3.oas.annotations.Hidden;
import lombok.extern.slf4j.Slf4j;
import org.example.yingaicodemother.common.BaseResponse;
import org.example.yingaicodemother.common.ResultUtils;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Hidden
@Slf4j
@RestControllerAdvice
/** @RestControllerAdvice的作用：
 * 用于标记全局异常处理类
 * 捕获并处理整个应用中抛出的异常
 */
public class GlobalExceptionHandler {
    @ExceptionHandler(BusinessException.class)//拦截自定义的异常
    public BaseResponse<?> BusinessExceptionHandler(BusinessException e){
        log.error("BusinessException",e);
        return ResultUtils.error(e.getCode(),e.getMessage());
    }
    @ExceptionHandler(RuntimeException.class)
    public BaseResponse<?> runtimeExceptionHandler(RuntimeException e) {
        log.error("RuntimeException", e);
        return ResultUtils.error(ErrorCode.SYSTEM_ERROR, "系统错误");
    }
}
