package com.example.Aspect.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {
    @Pointcut("execution(* com.example.Aspect.service.*.*(..))")
    public void pointCutMethod(){}

   //applied to all methods in service package
  //@Pointcut("within(com.example.Aspect.service)")
  //public void pointCutMethod(){}

    //applied to all services which are annotated with Service annotation
    //@Pointcut(@within(org.springframework.stereotype.Service)")
    //public void pointCutMethod(){}

    @Before("pointCutMethod()")
    public void beforeExecution(){
        System.out.println("Before execution");
    }
    @After("pointCutMethod()")
    public void afterExecution(){
        System.out.println("After execution");
    }

    @Around("pointCutMethod()")
    public void aroundExecution(ProceedingJoinPoint joinPoint) throws  Throwable{
        System.out.println("Before method execution");
        joinPoint.proceed();
        System.out.println("After method execution");
    }

    @AfterReturning("pointCutMethod()")
    public void afterReturingAdvice(){
        System.out.println("After execution of method");
    }
    @AfterThrowing("pointCutMethod()")
    public void afterThrowingAdvice(){
        System.out.println("After throwing exception");
    }

}
