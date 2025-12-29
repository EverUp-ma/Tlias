package com.myb.exception;

import com.myb.pojo.Result;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 *全局异常管理，将三层架构产生的异常进行整合
 *并以标准的Result格式返回给前端
 **/

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler
    public Result handleException(Exception e){
        return Result.error("[Error]服务器端错误,请联系管理人员!");
    }

    @ExceptionHandler
    public Result handleDuplicateKeyException(DuplicateKeyException e){
        String message = e.getMessage();
        int index = message.indexOf("Duplicate entry");
        String errorMessage = message.substring(index);
        String[] arr = errorMessage.split(" ");
        return Result.error(arr[2]+"已存在");
    }

}
