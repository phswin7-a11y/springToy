package com.example.springtoy.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * AOP(Aspect Oriented Programming)를 사용하여 메서드 실행 시간을 로그로 기록하는 클래스입니다.
 */
@Slf4j
@Aspect // 이 클래스가 Aspect(관심사)임을 선언합니다.
@Component // 스프링 빈으로 등록합니다.
public class LoggingAspect {

    /**
     * 컨트롤러 패키지의 모든 메서드 실행 전후에 실행되는 공통 로직입니다.
     * @param joinPoint 실행되는 메서드에 대한 정보를 담고 있습니다.
     */
    @Around("execution(* com.example.springtoy.controller..*.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        // 실제 메서드를 실행합니다.
        Object proceed = joinPoint.proceed();

        long executionTime = System.currentTimeMillis() - start;

        // 실행된 메서드 정보와 걸린 시간을 로그로 출력합니다.
        log.info("{} executed in {}ms", joinPoint.getSignature(), executionTime);
        return proceed;
    }
}
