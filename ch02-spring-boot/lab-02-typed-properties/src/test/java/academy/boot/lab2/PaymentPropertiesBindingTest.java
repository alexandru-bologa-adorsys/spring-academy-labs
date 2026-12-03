package academy.boot.lab2;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import java.net.URI;
import java.time.Duration;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class PaymentPropertiesBindingTest {

    @Autowired ApplicationContext context;

    @Test
    @DisplayName("TODO 1: application.yml is bound into PaymentProperties, with types converted")
    void bindsEverything() {
        PaymentProperties p = context.getBean(PaymentProperties.class);
        assertThat(p.apiKey()).isEqualTo("test-key-123");
        assertThat(p.baseUrl()).isEqualTo(URI.create("https://pay.example.com/v2"));
        assertThat(p.timeout()).isEqualTo(Duration.ofMillis(1500));
        assertThat(p.currencies()).containsExactly("EUR", "RON");
        assertThat(p.retry().maxAttempts()).isEqualTo(5);
    }

    @Test
    @DisplayName("TODO 1: values that are not configured get their defaults")
    void defaults() {
        PaymentProperties p = context.getBean(PaymentProperties.class);
        assertThat(p.retry().backoff()).isEqualTo(Duration.ofMillis(200));
    }
}
