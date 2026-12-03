package academy.web.lab3;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.client.RestClientTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withStatus;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;
import static org.springframework.http.HttpMethod.GET;

/**
 * A slice with only the client and Boot's RestClient.Builder. MockRestServiceServer plays the partner:
 * no network, and every request is checked.
 */
@RestClientTest(PartnerClient.class)
class PartnerClientTest {

    @Autowired PartnerClient client;
    @Autowired MockRestServiceServer partner;

    @Test
    @DisplayName("TODO 1: a quote is fetched from {base-url}/quotes/{sku} and mapped")
    void fetchesQuote() {
        partner.expect(requestTo("https://partner.example.com/api/quotes/KB-1")).andExpect(method(GET))
                .andRespond(withSuccess("""
                        {"sku":"KB-1","price":49.90,"currency":"EUR"}""", MediaType.APPLICATION_JSON));

        assertThat(client.quote("KB-1")).hasValueSatisfying(q -> {
            assertThat(q.price()).isEqualByComparingTo(new BigDecimal("49.90"));
            assertThat(q.currency()).isEqualTo("EUR");
        });
        partner.verify();
    }

    @Test
    @DisplayName("TODO 2: a 404 means 'no quote', not an error")
    void notFoundIsEmpty() {
        partner.expect(requestTo("https://partner.example.com/api/quotes/OLD-9"))
                .andRespond(withStatus(HttpStatus.NOT_FOUND));

        assertThat(client.quote("OLD-9")).isEmpty();
    }

    @Test
    @DisplayName("TODO 3: a 503 becomes a PartnerUnavailableException")
    void serverErrorIsUnavailable() {
        partner.expect(requestTo("https://partner.example.com/api/quotes/KB-1"))
                .andRespond(withStatus(HttpStatus.SERVICE_UNAVAILABLE));

        assertThatThrownBy(() -> client.quote("KB-1"))
                .isInstanceOf(PartnerUnavailableException.class)
                .hasMessageContaining("KB-1")
                .hasMessageContaining("503");
    }
}
