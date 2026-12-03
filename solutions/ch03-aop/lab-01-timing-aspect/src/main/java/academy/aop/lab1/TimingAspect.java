package academy.aop.lab1;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * Solution.
 * TODO 1: @Around with @annotation(...). The name comes from the signature's declaring type, not from
 *         getThis() (that's the CGLIB proxy class, e.g. PricingService$$SpringCGLIB$$0).
 * TODO 2: return proceed()'s result; catch Throwable only to record, then rethrow the same object.
 *         Recording in finally would also work, as long as the outcome is known.
 * TODO 3: @within(...) matches every method of a class carrying the annotation. Spring AOP only intercepts
 *         public (and, with CGLIB, protected/package-private) methods called through the proxy anyway.
 */
@Aspect
@Component
public class TimingAspect {

    private final TimingRecorder recorder;

    public TimingAspect(TimingRecorder recorder) {
        this.recorder = recorder;
    }

    @Around("@annotation(academy.aop.lab1.Timed) || @within(academy.aop.lab1.Timed)")
    public Object time(ProceedingJoinPoint pjp) throws Throwable {
        String operation = pjp.getSignature().getDeclaringType().getSimpleName() + "." + pjp.getSignature().getName();
        long start = System.nanoTime();
        try {
            Object result = pjp.proceed();
            recorder.record(operation, "ok", System.nanoTime() - start);
            return result;
        } catch (Throwable e) {
            recorder.record(operation, "error", System.nanoTime() - start);
            throw e;
        }
    }
}
