package com.example.todoapispring;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TimeMonitorAspect {

    @Around("@annotation(TimeMonitor)")
    public Object logTime(ProceedingJoinPoint joinPoint) throws Throwable{
        long start = System.currentTimeMillis();    // Start time of the code

        // As we have annotated this with @Around advice, the method can expect an object - ProceedingJoinPoint joinPoint
        // What is this ProceedingJoinPoint object?
        // The proceeding joint point is a special type of a joint point that we can use in the around advice,
        // which can help us to control when to start execution of the method (doSomething() method, in our case)
        // If you explore or go inside ProceedingJoinPoint, you'll see there is a proceed() method that is actually going to start the execution of our code.
        // It also throws an exception so we have to handle it.

        try {
            // Execute the join point
            Object result = joinPoint.proceed();
            return result;
        } catch (Throwable e) {
            System.out.println("Something went wrong during the execution.");
            throw e;
        } finally {
            long end = System.currentTimeMillis();

            long totalExecutionTime = end - start;
            System.out.println("Total time of the execution of the method: " + totalExecutionTime + "ms...");
        }
    }
}
