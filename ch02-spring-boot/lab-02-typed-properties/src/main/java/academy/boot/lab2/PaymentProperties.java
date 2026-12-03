package academy.boot.lab2;

import java.net.URI;
import java.time.Duration;
import java.util.List;

/**
 * All settings of the payment client, under the "payments" prefix (see application.yml).
 *
 * TODO 1: Turn this record into a @ConfigurationProperties class for the "payments" prefix and register it,
 *         so it can be injected like any bean. Missing values must get defaults:
 *           timeout -> 2s, currencies -> [EUR], retry.max-attempts -> 3, retry.backoff -> 200ms.
 *         (Hint: @DefaultValue works on record components, also on the nested record.)
 *
 * TODO 2: The application must refuse to start without an api-key, and with a base-url that isn't https.
 *         Use Bean Validation on this record (spring-boot-starter-validation is already on the classpath).
 */
public record PaymentProperties(
        String apiKey,
        URI baseUrl,
        Duration timeout,
        List<String> currencies,
        Retry retry) {

    public record Retry(int maxAttempts, Duration backoff) {
    }
}
