package com.myb.aop;

import com.myb.mapper.OperateLogMapper;
import com.myb.pojo.OperateLog;
import com.myb.utils.CurrentHolder;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class OperationLogAspect {

    @Autowired
    private OperateLogMapper operateLogMapper;

    @Around("@annotation(com.myb.anno.Log)")   // 定义切入方法为带Log注解的方法
    public Object saveOperationLog(ProceedingJoinPoint joinPoint) throws Throwable {

        long startTime = System.currentTimeMillis();   // 记录方法运行的开始时间

        // 运行方法
        Object result = joinPoint.proceed();
        // 计算运行时间
        long endTime = System.currentTimeMillis();
        long totalTime = endTime - startTime;

        // 构建日志对象
        OperateLog newLog = new OperateLog(
                CurrentHolder.getCurrentId(),
                LocalDateTime.now(),
                joinPoint.getTarget().getClass().getName(),
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()),
                result != null ? result.toString() : "void",
                totalTime
        );

        // 保存日志
        log.info("保存日志: {}",newLog);
        operateLogMapper.insert(newLog);
        return result;
    }
}
