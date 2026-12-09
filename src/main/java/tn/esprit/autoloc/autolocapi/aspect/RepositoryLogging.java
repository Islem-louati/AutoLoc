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

    // On utilise le même logger que celui de AgenceLoggerReporter (SLF4J)
    private static final Logger log = LoggerFactory.getLogger(RepositoryLogging.class);

    // Point de coupe : toutes les méthodes publiques du package repository
    @Before("execution(* tn.esprit.autoloc.autolocapi.repository.*.*(..))")
    public void logBeforeRepositoryMethod(JoinPoint joinPoint) {
        log.info("Début de l'exécution de : {} dans la classe {}",
                joinPoint.getSignature().getName(),
                joinPoint.getTarget().getClass().getSimpleName());
    }

    @After("execution(* tn.esprit.autoloc.autolocapi.repository.*.*(..))")
    public void logAfterRepositoryMethod(JoinPoint joinPoint) {
        log.info("Fin de l'exécution de : {} dans la classe {}",
                joinPoint.getSignature().getName(),
                joinPoint.getTarget().getClass().getSimpleName());
    }
}