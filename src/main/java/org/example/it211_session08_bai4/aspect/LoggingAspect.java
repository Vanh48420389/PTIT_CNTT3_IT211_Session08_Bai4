package org.example.it211_session08_bai4.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @AfterThrowing(pointcut = "execution(* org.example.it211_session08_bai4.service.*.*(..))", throwing = "ex")
    public void logExceptionSilently(JoinPoint joinPoint, Exception ex) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();

        System.err.println("=== [SILENT LOGGING ALERT] ===");
        System.err.println("Location: " + className + "." + methodName);
        System.err.println("Exception: " + ex.getClass().getSimpleName());
        System.err.println("Message: " + ex.getMessage());
        System.err.println("==============================");
    }
}