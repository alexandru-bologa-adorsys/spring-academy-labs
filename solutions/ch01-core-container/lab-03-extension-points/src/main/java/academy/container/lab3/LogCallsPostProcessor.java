package academy.container.lab3;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.stereotype.Component;
import org.springframework.util.ClassUtils;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * SOLUTION 1: BeanPostProcessors are created before all other beans, because the container needs
 * them to process everything else. Any bean a BPP depends on directly is created that early too,
 * and so misses the processors that aren't registered yet (no @Transactional, no @Async, ...).
 * ObjectProvider defers the lookup until the first call.
 * A JDK proxy only implements the interfaces: code that injects FriendlyGreeter (the class) now
 * fails at startup with BeanNotOfRequiredTypeException. That is why Spring Boot defaults to CGLIB
 * class-based proxies (spring.aop.proxy-target-class=true).
 */
@Component
public class LogCallsPostProcessor implements BeanPostProcessor {

    private final ObjectProvider<CallLog> callLog;

    public LogCallsPostProcessor(ObjectProvider<CallLog> callLog) {
        this.callLog = callLog;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        if (AnnotationUtils.findAnnotation(bean.getClass(), LogCalls.class) == null) {
            return bean;
        }
        return Proxy.newProxyInstance(
                bean.getClass().getClassLoader(),
                ClassUtils.getAllInterfaces(bean),
                (proxy, method, args) -> {
                    String argList = args == null ? "" : Arrays.stream(args).map(String::valueOf).collect(Collectors.joining(", "));
                    callLog.getObject().record(method.getName() + "(" + argList + ")");
                    try {
                        return method.invoke(bean, args);
                    } catch (InvocationTargetException e) {
                        throw e.getTargetException();   // rethrow the real exception, not the reflection wrapper
                    }
                });
    }
}
