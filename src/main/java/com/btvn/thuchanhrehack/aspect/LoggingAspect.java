package com.btvn.thuchanhrehack.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Pointcut("execution(* com.btvn.thuchanhrehack.service.MenuItemService.create*(..)) || " +
            "execution(* com.btvn.thuchanhrehack.service.MenuItemService.update*(..)) || " +
            "execution(* com.btvn.thuchanhrehack.service.MenuItemService.patch*(..))")
    public void menuItemWriteOperations() {

    }

    @Before("menuItemWriteOperations()")
    public void logBeforeMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getName();
        logger.info("[AOP LOG] Thực thi phương thức: {}.{} ", methodName, className);
    }


}
