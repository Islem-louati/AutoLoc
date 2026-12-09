package tn.esprit.autoloc.autolocapi.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Aspect
@Component
public class RepositoryLogging {

    private final Logger logger = Logger.getLogger(getClass().getName());

    @Before("execution(* tn.esprit.autoloc.autolocapi.repository.*.*(..))")
    public void logMethodEntry(JoinPoint joinPoint) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        logger.info("Début de l'exécution - Classe: " + className + ", Méthode: " + methodName);
    }

    @After("execution(* tn.esprit.autoloc.autolocapi.repository.*.*(..))")
    public void logMethodExit(JoinPoint joinPoint) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        logger.info("Fin de l'exécution - Classe: " + className + ", Méthode: " + methodName);
    }
}