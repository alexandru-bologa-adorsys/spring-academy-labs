package academy.boot.lab2;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.autoconfigure.context.ConfigurationPropertiesAutoConfiguration;
import org.springframework.boot.autoconfigure.validation.ValidationAutoConfiguration;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

/** Loads only the properties binding (no application.yml), so every value comes from the test. */
class PaymentPropertiesDefaultsTest {

    private final ApplicationContextRunner runner = new ApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(ConfigurationPropertiesAutoConfiguration.class,
                    ValidationAutoConfiguration.class))
            .withUserConfiguration(ScanProperties.class);

    @Test
    @DisplayName("TODO 1: with only the required values set, every other value has its default")
    void defaults() {
        runner.withPropertyValues("payments.api-key=k", "payments.base-url=https://pay.test").run(ctx -> {
            assertThat(ctx).hasNotFailed();
            PaymentProperties p = ctx.getBean(PaymentProperties.class);
            assertThat(p.timeout()).isEqualTo(Duration.ofSeconds(2));
            assertThat(p.currencies()).containsExactly("EUR");
            assertThat(p.retry().maxAttempts()).isEqualTo(3);
            assertThat(p.retry().backoff()).isEqualTo(Duration.ofMillis(200));
        });
    }

    @Test
    @DisplayName("TODO 2: startup fails without an api-key")
    void apiKeyIsRequired() {
        runner.withPropertyValues("payments.base-url=https://pay.test")
                .run(ctx -> assertThat(ctx).hasFailed());
    }

    @Test
    @DisplayName("TODO 2: startup fails with a plain http base-url")
    void httpsIsRequired() {
        runner.withPropertyValues("payments.api-key=k", "payments.base-url=http://pay.test")
                .run(ctx -> assertThat(ctx).hasFailed());
    }

    @Configuration(proxyBeanMethods = false)
    @ConfigurationPropertiesScan(basePackageClasses = PaymentProperties.class)
    static class ScanProperties {
    }
}
