package com.ex04.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ServiceExceptionLoggingAspect {
    private static final Logger log = LoggerFactory.getLogger(ServiceExceptionLoggingAspect.class);

    @AfterThrowing(pointcut = "within(com.ex04.service..*)", throwing = "exception")
    public void logServiceException(JoinPoint joinPoint, RuntimeException exception) {
        String className = joinPoint.getSignature().getDeclaringType().getSimpleName();
        String methodName = joinPoint.getSignature().getName();

        log.warn(
                "SECURITY_LOG service_exception class={} method={} exception={} message={}",
                className,
                methodName,
                exception.getClass().getSimpleName(),
                exception.getMessage()
        );
    }
}
