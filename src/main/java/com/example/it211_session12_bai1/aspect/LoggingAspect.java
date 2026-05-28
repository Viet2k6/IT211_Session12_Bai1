package com.example.it211_session12_bai1.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.example.it211_session12_bai1.controller.*.*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        logger.info("[Before] Method: {} | Params: {}", methodName, Arrays.toString(args));
    }

    @AfterReturning(pointcut = "execution(* com.example.it211_session12_bai1.service.*.*(..))", returning = "result")
    public void logAfterService(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        logger.info("[AfterReturning] Method: {} | Result: {}", methodName, result);
    }

    @Around("execution(* com.example.it211_session12_bai1.controller.*.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        
        Object proceed = joinPoint.proceed();
        
        long executionTime = System.currentTimeMillis() - start;
        String methodName = joinPoint.getSignature().getName();
        logger.info("[Around] Method: {} executed in {} ms", methodName, executionTime);
        
        return proceed;
    }
}
