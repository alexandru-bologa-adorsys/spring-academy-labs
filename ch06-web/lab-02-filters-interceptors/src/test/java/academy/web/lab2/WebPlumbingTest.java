package academy.web.lab2;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/** Runs a real Tomcat on a random port: headers, commits and CORS behave exactly as in production. */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class WebPlumbingTest {

    @Autowired TestRestTemplate http;

    @Test
    @DisplayName("TODO 1: an incoming correlation id is used for the request and echoed back")
    void keepsIncomingCorrelationId() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Correlation-Id", "abc-123");
        ResponseEntity<Map> response = http.exchange("/api/ping", HttpMethod.GET, new HttpEntity<>(headers), Map.class);

        assertThat(response.getHeaders().getFirst("X-Correlation-Id")).isEqualTo("abc-123");
        assertThat(response.getBody()).containsEntry("correlationId", "abc-123");
    }

    @Test
    @DisplayName("TODO 1: without a correlation id, a new one is generated")
    void generatesCorrelationId() {
        ResponseEntity<Map> response = http.getForEntity("/api/ping", Map.class);

        String id = response.getHeaders().getFirst("X-Correlation-Id");
        assertThat(id).matches("[0-9a-f-]{36}");
        assertThat(response.getBody()).containsEntry("correlationId", id);
    }

    @Test
    @DisplayName("TODO 2: responses name the handler method in X-Handler")
    void handlerHeader() {
        ResponseEntity<Map> response = http.getForEntity("/api/ping", Map.class);
        assertThat(response.getHeaders().getFirst("X-Handler")).isEqualTo("PingController#ping");
    }

    @Test
    @DisplayName("TODO 3: a CORS preflight from the SPA's origin is allowed")
    void preflightFromApp() {
        ResponseEntity<String> response = preflight("https://app.example.com");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getHeaders().getAccessControlAllowOrigin()).isEqualTo("https://app.example.com");
        assertThat(response.getHeaders().getAccessControlAllowMethods()).contains(HttpMethod.PUT);
    }

    @Test
    @DisplayName("A preflight from any other origin is refused (guard: passes now, must keep passing)")
    void preflightFromElsewhere() {
        assertThat(preflight("https://evil.example.org").getStatusCode()).isEqualTo(HttpStatus.FORBIDDEN);
    }

    private ResponseEntity<String> preflight(String origin) {
        HttpHeaders headers = new HttpHeaders();
        headers.setOrigin(origin);
        headers.setAccessControlRequestMethod(HttpMethod.PUT);
        headers.set("Access-Control-Request-Headers", "content-type");
        return http.exchange("/api/notes/1", HttpMethod.OPTIONS, new HttpEntity<>(headers), String.class);
    }
}
