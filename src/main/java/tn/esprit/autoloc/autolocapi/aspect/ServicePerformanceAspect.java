package tn.esprit.autoloc.autolocapi.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Aspect
@Component
public class ServicePerformanceAspect {

    private final Logger logger = Logger.getLogger(getClass().getName());

    @Around("execution(* tn.esprit.autoloc.autolocapi.service.*.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();

        logger.info("Début de l'exécution - Classe: " + className + ", Méthode: " + methodName);

        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();
        long executionTime = endTime - startTime;

        logger.info("Fin de l'exécution - Classe: " + className + ", Méthode: " + methodName + ", Temps d'exécution: " + executionTime + " ms");

        return result;
    }
}