package com.rikkei.ss8.btth2.support.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class DataSanitizationAspect {
    @Around("execution(* com.rikkei.ss8.btth2.service.TicketService.bookTicket(..))")
    public Object sanitizePassengerName(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        if (args.length >= 2 && args[1] instanceof String passengerName) {
            String normalized = passengerName.trim().toUpperCase();
            args[1] = normalized;
        }
        return joinPoint.proceed(args);
    }
}

