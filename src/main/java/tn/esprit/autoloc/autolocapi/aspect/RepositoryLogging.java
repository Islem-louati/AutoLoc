package tn.esprit.autoloc.autolocapi.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class RepositoryLogging {

    private static final Logger log = LoggerFactory.getLogger(RepositoryLogging.class);

    @Before("execution(* tn.esprit.autoloc.autolocapi.repository.*.*(..))")
    public void logMethodEntry(JoinPoint joinPoint) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        log.info("Début de l'exécution - Classe: {}, Méthode: {}", className, methodName);
    }

    @After("execution(* tn.esprit.autoloc.autolocapi.repository.*.*(..))")
    public void logMethodExit(JoinPoint joinPoint) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        log.info("Fin de l'exécution - Classe: {}, Méthode: {}", className, methodName);
    }
}