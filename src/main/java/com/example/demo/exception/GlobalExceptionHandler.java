package com.example.demo.exception;

import com.example.demo.common.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(Exception e) {
        e.printStackTrace();

        String msg = "系统开小差了，请稍后再试";

        if (e.getMessage() != null) {
            String m = e.getMessage();
            if (m.contains("foreign key constraint fails")) {
                msg = "部门编号不存在，请检查后重试";
            } else if (m.contains("Duplicate entry")) {
                msg = "员工编号已存在，不能重复添加";
            } else if (m.contains("Data truncation")) {
                msg = "输入的数据格式不正确";
            }
        }

        return Result.error(msg);
    }
}
