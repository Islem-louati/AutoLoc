package tn.esprit.autoloc.autolocapi.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ServicePerformanceAspect {
    private static final Logger log = LoggerFactory.getLogger(ServicePerformanceAspect.class);

    // Point de coupe : toutes les méthodes publiques du package service
    @Around("execution(* tn.esprit.autoloc.autolocapi.service.*.*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        // Exécution de la méthode interceptée
        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();
        log.info("Temps d'exécution de la méthode {} : {} ms",
                joinPoint.getSignature().getName(),
                (end - start));

        return result;
    }
}