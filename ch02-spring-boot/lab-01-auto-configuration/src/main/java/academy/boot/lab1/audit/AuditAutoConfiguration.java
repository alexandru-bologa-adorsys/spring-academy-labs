package academy.boot.lab1.audit;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

/**
 * The auto-configuration our "audit starter" ships. Applications that depend on the starter should get a
 * ready-to-use AuditClient without writing any configuration.
 *
 * TODO 1: An application that declares its own AuditClient bean must win. Today both beans end up in the
 *         context. Make this bean back off.
 * TODO 2: audit.enabled=false must switch the whole auto-configuration off. When the property is not set
 *         at all, it must stay on.
 * TODO 3: This class lives outside the application's packages, so component scanning never finds it
 *         (and it must not). Register it the way Boot discovers auto-configurations.
 *         Hint: src/main/resources/META-INF/spring/...
 */
@AutoConfiguration
@EnableConfigurationProperties(AuditProperties.class)
public class AuditAutoConfiguration {

    @Bean
    AuditClient auditClient(AuditProperties properties) {
        return new AuditClient(properties.endpoint(), properties.timeout());
    }
}
