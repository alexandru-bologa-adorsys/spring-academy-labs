package academy.ops.lab3;

import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;

/**
 * Calls the rates service over HTTP.
 *
 * TODO 3: Calls made by this client don't appear in the http.client.requests metric (and would carry no trace
 *         headers). Build the client so Boot's observation support applies to it.
 */
@Component
public class RatesClient {

    private final RestClient http;
    private final Environment env;

    public RatesClient(Environment env) {
        this.env = env;
        this.http = RestClient.create();
    }

    public BigDecimal vatRate(String currency) {
        String port = env.getProperty("local.server.port", "8080");   // the rates service is this same app
        return http.get()
                .uri("http://localhost:{port}/internal/rates/{currency}", port, currency)
                .retrieve()
                .body(BigDecimal.class);
    }
}
