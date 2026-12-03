package academy.ops.lab3;

import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;

/**
 * Solution (TODO 3): Boot's RestClient.Builder is configured with the ObservationRegistry, so every request
 * becomes an observation: an http.client.requests timer, a client span, and a traceparent header.
 */
@Component
public class RatesClient {

    private final RestClient http;
    private final Environment env;

    public RatesClient(Environment env, RestClient.Builder builder) {
        this.env = env;
        this.http = builder.build();
    }

    public BigDecimal vatRate(String currency) {
        String port = env.getProperty("local.server.port", "8080");
        return http.get()
                .uri("http://localhost:{port}/internal/rates/{currency}", port, currency)
                .retrieve()
                .body(BigDecimal.class);
    }
}
