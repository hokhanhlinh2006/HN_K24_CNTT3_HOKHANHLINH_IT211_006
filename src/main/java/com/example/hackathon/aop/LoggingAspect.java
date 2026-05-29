package com.example.hackathon.aop;

import lombok.extern.slf4j.Slf4j;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    @Before("execution(* com.example.hackathon.service..*.*(..))")
    public void logMethod(JoinPoint joinPoint) {

        String methodName =
                joinPoint.getSignature().getName();

        log.info("Method: {}", methodName);
    }
}