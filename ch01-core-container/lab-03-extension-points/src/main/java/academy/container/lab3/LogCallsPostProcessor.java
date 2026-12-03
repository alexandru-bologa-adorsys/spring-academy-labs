package academy.container.lab3;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

/**
 * This is how @Transactional, @Async and @Cacheable work under the hood: a BeanPostProcessor
 * swaps the real bean for a proxy after initialization. Here you build a tiny one yourself.
 *
 * TODO 1: In postProcessAfterInitialization, if the bean's class is annotated with @LogCalls,
 *  return a JDK dynamic proxy (java.lang.reflect.Proxy) that implements all the bean's interfaces.
 *  On every call, the proxy records "methodName(arg1, arg2)" in the CallLog, then calls the real bean.
 *  Return every other bean unchanged.
 *  Hints: ClassUtils.getAllInterfaces(bean), AnnotationUtils.findAnnotation(bean.getClass(), LogCalls.class).
 *  Questions:
 *  - Why is CallLog injected through an ObjectProvider instead of directly?
 *    (Look for "is not eligible for getting processed by all BeanPostProcessors" in the log.)
 *  - After your change, what happens to a class that injects FriendlyGreeter (the class, not the interface)?
 */
@Component
public class LogCallsPostProcessor implements BeanPostProcessor {

    private final ObjectProvider<CallLog> callLog;

    public LogCallsPostProcessor(ObjectProvider<CallLog> callLog) {
        this.callLog = callLog;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        return bean;
    }
}
