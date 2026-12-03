package academy.aop.lab1;

import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * Times every call to a @Timed method and records a sample in the TimingRecorder.
 * The operation name is "SimpleClassName.methodName", for example "PricingService.quote".
 *
 * TODO 1: Add an @Around advice for methods annotated with @Timed. Measure the call with System.nanoTime()
 *         and record it with outcome "ok". Get the names from the ProceedingJoinPoint's signature.
 *         Careful: the target class may be a CGLIB subclass. Which class name do you want?
 *
 * TODO 2: The advice must return the method's result unchanged. When the method throws, record the sample
 *         with outcome "error" and let the same exception reach the caller.
 *
 * TODO 3: @Timed on a class means "time every public method of this class". Extend the pointcut.
 */
@Aspect
@Component
public class TimingAspect {

    private final TimingRecorder recorder;

    public TimingAspect(TimingRecorder recorder) {
        this.recorder = recorder;
    }
}
