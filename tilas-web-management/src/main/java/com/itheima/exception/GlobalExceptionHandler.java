package com.itheima.exception;

import com.itheima.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器，spring提供的统一异常处理类，不用try/catch
 * 前端可以接收到出错的信息，然后进行提示
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 统一处理其他的所有异常
     */
    @ExceptionHandler
    public Result handleException(Exception e){
        log.error("程序出错啦!", e);
        return Result.error("程序出错啦, 请联系管理员");
    }

    /**
     * 统一处理已存在的异常
     */
    @ExceptionHandler
    public Result handleDuplicateKeyException(DuplicateKeyException e){ //通用的已存在异常的写法
                                               // ex: 如果前端要修改电话号为已存在的电话号，就会返回“137...已存在”
        log.error("程序出错啦!", e);
        String message = e.getMessage();
        int i = message.indexOf("Duplicate entry");
        String errMsg = message.substring(i);
        String[] arr = errMsg.split(" ");
        return Result.error(arr[2] + "已存在");
    }
}
