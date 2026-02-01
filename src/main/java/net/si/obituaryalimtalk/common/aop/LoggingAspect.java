package net.si.obituaryalimtalk.common.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Pointcut("within(net.si.obituaryalimtalk..*) && !within(net.si.obituaryalimtalk.common..*)")
    public void applicationPackagePointcut() {
    }

    @Around("applicationPackagePointcut()")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().toShortString();
        log.debug(">>>>> Method Start: {}", methodName);
        
        long start = System.currentTimeMillis();
        try {
            Object result = joinPoint.proceed();
            long duration = System.currentTimeMillis() - start;
            log.debug("<<<<< Method End: {} ({}ms)", methodName, duration);
            return result;
        } catch (Throwable e) {
            log.error("!!!!! Exception in {}: {}", methodName, e.getMessage());
            throw e;
        }
    }
}

