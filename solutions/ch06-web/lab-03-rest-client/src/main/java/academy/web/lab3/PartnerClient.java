package academy.web.lab3;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Optional;

/**
 * Solution.
 * TODO 1: Boot's RestClient.Builder carries the configured message converters, observation support and, in a
 *         @RestClientTest, the MockRestServiceServer binding. The builder is prototype-scoped: customising it here
 *         doesn't affect other clients.
 * TODO 2: exchange() gives full control over the response. A 404 becomes Optional.empty().
 * TODO 3: 5xx answers become a domain exception; other 4xx still raise Spring's HttpClientErrorException.
 */
@Component
public class PartnerClient {

    private final RestClient http;

    public PartnerClient(RestClient.Builder builder, @Value("${partner.base-url}") String baseUrl) {
        this.http = builder.baseUrl(baseUrl).build();
    }

    public Optional<Quote> quote(String sku) {
        return http.get()
                .uri("/quotes/{sku}", sku)
                .exchange((request, response) -> {
                    HttpStatusCode status = response.getStatusCode();
                    if (status.isSameCodeAs(HttpStatus.NOT_FOUND)) {
                        return Optional.empty();
                    }
                    if (status.is5xxServerError()) {
                        throw new PartnerUnavailableException(
                                "Partner could not price " + sku + ": HTTP " + status.value());
                    }
                    if (status.isError()) {
                        throw new IllegalStateException("Unexpected answer for " + sku + ": HTTP " + status.value());
                    }
                    return Optional.ofNullable(response.bodyTo(Quote.class));
                });
    }
}
