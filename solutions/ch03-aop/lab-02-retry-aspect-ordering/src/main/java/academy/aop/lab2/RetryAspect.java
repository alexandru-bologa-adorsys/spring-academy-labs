package academy.aop.lab2;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.dao.TransientDataAccessException;
import org.springframework.stereotype.Component;

/**
 * Solution.
 * TODO 1: @Order with a value lower than the transaction advisor's (Ordered.LOWEST_PRECEDENCE) makes this the
 *         outer advice: retry -> [transaction -> method]. Each proceed() starts and ends a full transaction,
 *         so a failed attempt is rolled back before the next one.
 * TODO 2: catch only TransientDataAccessException; everything else propagates on the first attempt.
 * TODO 3: binding "@annotation(retry)" passes the annotation instance to the advice.
 */
@Aspect
@Component
@Order(Ordered.LOWEST_PRECEDENCE - 1)
public class RetryAspect {

    @Around("@annotation(retry)")
    public Object retry(ProceedingJoinPoint pjp, Retry retry) throws Throwable {
        int attempt = 0;
        while (true) {
            attempt++;
            try {
                return pjp.proceed();
            } catch (TransientDataAccessException e) {
                if (attempt >= retry.maxAttempts()) {
                    throw e;
                }
            }
        }
    }
}
