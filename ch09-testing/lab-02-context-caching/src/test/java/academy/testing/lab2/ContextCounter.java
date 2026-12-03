package academy.testing.lab2;

import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.event.ContextClosedEvent;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Course plumbing, don't change: counts how many application contexts the test suite starts and closes.
 * Registered for every SpringApplication through src/test/resources/META-INF/spring.factories.
 */
public class ContextCounter implements ApplicationContextInitializer<ConfigurableApplicationContext> {

    private static final AtomicInteger started = new AtomicInteger();
    private static final AtomicInteger closed = new AtomicInteger();

    @Override
    public void initialize(ConfigurableApplicationContext context) {
        started.incrementAndGet();
        context.addApplicationListener(event -> {
            if (event instanceof ContextClosedEvent closedEvent && closedEvent.getApplicationContext() == context) {
                closed.incrementAndGet();
            }
        });
    }

    public static int started() {
        return started.get();
    }

    public static int closed() {
        return closed.get();
    }
}
