package academy.web.lab3;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Optional;

/**
 * Client for the pricing partner's API: GET {base-url}/quotes/{sku} returns a Quote as JSON.
 *
 * TODO 1: The client is created with RestClient.create(), so it ignores everything Boot configured: message
 *         converters, observability, and (in the tests) the mock server. Build it from the RestClient.Builder that
 *         Boot provides instead, with partner.base-url as the base URL.
 *
 * TODO 2: The partner answers 404 for a sku it doesn't price. That's a normal answer, not an error:
 *         return Optional.empty().
 *
 * TODO 3: When the partner answers with any 5xx, throw a PartnerUnavailableException whose message contains the
 *         sku and the status code, instead of Spring's generic HttpServerErrorException.
 */
@Component
public class PartnerClient {

    private final RestClient http;

    public PartnerClient(RestClient.Builder builder, @Value("${partner.base-url}") String baseUrl) {
        this.http = RestClient.create(baseUrl);
    }

    public Optional<Quote> quote(String sku) {
        Quote quote = http.get()
                .uri("/quotes/{sku}", sku)
                .retrieve()
                .body(Quote.class);
        return Optional.ofNullable(quote);
    }
}
