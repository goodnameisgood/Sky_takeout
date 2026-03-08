package com.sky.handler;

import com.sky.constant.MessageConstant;
import com.sky.exception.BaseException;
import com.sky.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLIntegrityConstraintViolationException;

/**
 * 全局异常处理器，处理项目中抛出的业务异常
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    /**
     * 捕获业务异常
     * @param ex
     * @return
     */
    @ExceptionHandler
//    这个注解表示当项目中抛出BaseException异常时，会调用这个方法进行处理
//     * @param ex 捕获到的异常对象
//     * @return 返回一个Result对象，包含错误信息
//     */
    public Result exceptionHandler(BaseException ex){
        log.error("异常信息：{}", ex.getMessage());
        return Result.error(ex.getMessage());
    }

    /**
     *
    捕获SQLIntegrityConstraintViolationException异常，这个异常通常是由于数据库约束冲突引起的，比如插入重复的主键或者违反唯一约束等。
     * @param ex 捕获到的SQLIntegrityConstraintViolationException异常对象
     * @return 返回一个Result对象，包含错误信息
     */
    @ExceptionHandler
    public Result exceptionHandler(SQLIntegrityConstraintViolationException ex){
        String message = ex.getMessage();
        if(message.contains("Duplicate entry")){
            String[] split = message.split(" ");
            String msg = split[2] + MessageConstant.ALREADY_EXISTS;
            log.error("异常信息：{}", msg);
            return Result.error(msg);
        }else{
            return Result.error(message);
        }
    }
}
