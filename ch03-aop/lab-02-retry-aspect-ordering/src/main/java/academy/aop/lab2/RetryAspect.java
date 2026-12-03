package academy.aop.lab2;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * A home-made retry aspect (in production you would use Spring Retry or Resilience4j; the ordering problem
 * is exactly the same there).
 *
 * TODO 1: BookingService.book is both @Retry and @Transactional. Each attempt must run in its OWN transaction,
 *         so a failed attempt is rolled back before the next one starts. Today the retries happen inside a
 *         single transaction. Both advisors have the same (lowest) precedence, so their order is not defined.
 *         Make the order explicit. Which one must be the outer one?
 *
 * TODO 2: Only a TransientDataAccessException is worth retrying. Anything else (an invalid seat, say)
 *         must reach the caller after the first attempt.
 *
 * TODO 3: Respect the annotation's maxAttempts instead of the hard-coded 3.
 *         Hint: an advice can receive the annotation as a parameter.
 */
@Aspect
@Component
public class RetryAspect {

    @Around("@annotation(academy.aop.lab2.Retry)")
    public Object retry(ProceedingJoinPoint pjp) throws Throwable {
        int attempt = 0;
        while (true) {
            attempt++;
            try {
                return pjp.proceed();
            } catch (Exception e) {
                if (attempt >= 3) {
                    throw e;
                }
            }
        }
    }
}
