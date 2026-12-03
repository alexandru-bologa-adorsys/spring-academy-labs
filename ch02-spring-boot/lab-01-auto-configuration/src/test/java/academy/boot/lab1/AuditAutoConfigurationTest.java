package academy.boot.lab1;

import academy.boot.lab1.audit.AuditAutoConfiguration;
import academy.boot.lab1.audit.AuditClient;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

/** Tests the auto-configuration in isolation, without starting an application. */
class AuditAutoConfigurationTest {

    private final ApplicationContextRunner runner = new ApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(AuditAutoConfiguration.class));

    @Test
    @DisplayName("With no configuration, a default AuditClient is provided")
    void providesDefault() {
        runner.run(ctx -> {
            assertThat(ctx).hasSingleBean(AuditClient.class);
            assertThat(ctx.getBean(AuditClient.class).timeout()).isEqualTo(Duration.ofSeconds(2));
        });
    }

    @Test
    @DisplayName("audit.* properties are bound")
    void bindsProperties() {
        runner.withPropertyValues("audit.endpoint=https://audit.test/e", "audit.timeout=500ms").run(ctx -> {
            AuditClient client = ctx.getBean(AuditClient.class);
            assertThat(client.endpoint()).isEqualTo("https://audit.test/e");
            assertThat(client.timeout()).isEqualTo(Duration.ofMillis(500));
        });
    }

    @Test
    @DisplayName("TODO 1: the application's own AuditClient replaces the default")
    void backsOffForUserBean() {
        runner.withUserConfiguration(CustomAuditConfig.class).run(ctx -> {
            assertThat(ctx).hasSingleBean(AuditClient.class);
            assertThat(ctx.getBean(AuditClient.class).endpoint()).isEqualTo("https://custom.audit/e");
        });
    }

    @Test
    @DisplayName("TODO 2: audit.enabled=false switches the auto-configuration off")
    void canBeDisabled() {
        runner.withPropertyValues("audit.enabled=false")
                .run(ctx -> assertThat(ctx).doesNotHaveBean(AuditClient.class));
    }

    @Configuration(proxyBeanMethods = false)
    static class CustomAuditConfig {
        @Bean
        AuditClient myAuditClient() {
            return new AuditClient("https://custom.audit/e", Duration.ofSeconds(10));
        }
    }
}
