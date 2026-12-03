package academy.container.lab3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;

import java.lang.reflect.Proxy;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class LogCallsPostProcessorTest {

    @Autowired @Qualifier("friendlyGreeter") Greeter friendly;
    @Autowired @Qualifier("plainGreeter") Greeter plain;
    @Autowired CallLog callLog;

    @BeforeEach
    void clear() {
        callLog.clear();
    }

    @Test
    @DisplayName("TODO 1: calls on a @LogCalls bean are recorded")
    void annotatedBeanIsLogged() {
        assertThat(friendly.greet("Ana")).isEqualTo("Hello, Ana");
        assertThat(callLog.calls()).containsExactly("greet(Ana)");
    }

    @Test
    @DisplayName("TODO 1: the @LogCalls bean is a JDK dynamic proxy")
    void annotatedBeanIsAProxy() {
        assertThat(Proxy.isProxyClass(friendly.getClass())).isTrue();
    }

    @Test
    @DisplayName("Beans without @LogCalls are left alone")
    void plainBeanIsUntouched() {
        assertThat(plain.greet("Ana")).isEqualTo("Hi Ana");
        assertThat(plain).isInstanceOf(PlainGreeter.class);
        assertThat(callLog.calls()).isEmpty();
    }
}
