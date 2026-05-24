package atmin.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import java.util.UUID;

@Aspect
@Component
@Slf4j
public class SystemFailureMonitorAspect {

    @AfterThrowing(pointcut = "execution(* atmin.service.*.*(..))", throwing = "ex")
    public void monitorException(Exception ex) {
        MDC.put("requestId", UUID.randomUUID().toString());

        log.error("Hệ thống phát sinh lỗi: {}. Chi tiết: {}", ex.getMessage(), ex.toString());

        MDC.clear();
    }
}