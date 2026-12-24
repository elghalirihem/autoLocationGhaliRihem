package tn.esprit.spring.autolocationghalirihem.configuration;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class LoggingAspect {
    @Before("execution( public * tn.esprit.spring.autolocationghalirihem.ServiceIMPL.*.*(..))")
    public void logMethodEntry(JoinPoint joinPoint) {
        log.info("Debut methode : " + joinPoint.getSignature().getName() + " : ");
    }

}
