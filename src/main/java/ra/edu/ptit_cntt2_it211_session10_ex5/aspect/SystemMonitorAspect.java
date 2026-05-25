package ra.edu.ptit_cntt2_it211_session10_ex5.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class SystemMonitorAspect {

    @AfterThrowing(
            pointcut = "execution(* ra.edu.ptit_cntt2_it211_session10_ex5.service..*(..))",
            throwing = "ex"
    )
    public void logServiceException(JoinPoint joinPoint, Exception ex) {
        String requestId = MDC.get("requestId");
        String className = joinPoint.getSignature().getDeclaringType().getSimpleName();
        String methodName = joinPoint.getSignature().getName();

        log.error("[{}] - [{}.<{}>] - Error: {}",
                requestId,
                className,
                methodName,
                ex.getMessage(),
                ex);
    }
}
