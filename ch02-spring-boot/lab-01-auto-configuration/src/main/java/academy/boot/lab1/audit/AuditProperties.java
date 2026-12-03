package academy.boot.lab1.audit;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

import java.time.Duration;

/** Settings under the "audit" prefix, for example audit.endpoint=https://audit.internal/events */
@ConfigurationProperties("audit")
public record AuditProperties(
        @DefaultValue("true") boolean enabled,
        @DefaultValue("https://audit.example.com/events") String endpoint,
        @DefaultValue("2s") Duration timeout) {
}
