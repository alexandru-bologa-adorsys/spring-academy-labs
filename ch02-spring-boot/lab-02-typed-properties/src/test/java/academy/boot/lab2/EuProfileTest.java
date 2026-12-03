package academy.boot.lab2;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.ActiveProfiles;

import java.net.URI;
import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("eu")
class EuProfileTest {

    @Autowired ApplicationContext context;

    @Test
    @DisplayName("TODO 3: the eu profile overrides base-url and currencies and inherits everything else")
    void euOverrides() {
        PaymentProperties p = context.getBean(PaymentProperties.class);
        assertThat(p.baseUrl()).isEqualTo(URI.create("https://eu.pay.example.com/v2"));
        assertThat(p.currencies()).containsExactly("EUR");
        assertThat(p.timeout()).isEqualTo(Duration.ofMillis(1500));    // inherited from application.yml
        assertThat(p.apiKey()).isEqualTo("test-key-123");               // inherited
    }
}
