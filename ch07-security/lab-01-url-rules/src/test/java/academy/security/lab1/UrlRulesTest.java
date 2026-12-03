package academy.security.lab1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

import static org.assertj.core.api.Assertions.assertThat;

/** A real server, so the error dispatch to /error happens exactly as in production. */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class UrlRulesTest {

    @Autowired TestRestTemplate http;

    private HttpStatusCode status(TestRestTemplate client, HttpMethod method, String url) {
        return client.exchange(url, method, null, String.class).getStatusCode();
    }

    @Test
    @DisplayName("Admins can delete products (guard: passes now, must keep passing)")
    void adminDeletes() {
        assertThat(status(http.withBasicAuth("admin", "admin"), HttpMethod.DELETE, "/api/products/1"))
                .isEqualTo(HttpStatus.NO_CONTENT);
    }

    @Test
    @DisplayName("TODO 1: anonymous users can browse products")
    void anonymousCanBrowse() {
        assertThat(status(http, HttpMethod.GET, "/api/products")).isEqualTo(HttpStatus.OK);
        assertThat(status(http, HttpMethod.GET, "/api/products/7")).isEqualTo(HttpStatus.OK);
    }

    @Test
    @DisplayName("TODO 1: a normal user can't delete products")
    void userCannotDelete() {
        assertThat(status(http.withBasicAuth("alice", "alice"), HttpMethod.DELETE, "/api/products/1"))
                .isEqualTo(HttpStatus.FORBIDDEN);
    }

    @Test
    @DisplayName("TODO 2: endpoints without an explicit rule are denied, even to logged-in users")
    void denyByDefault() {
        assertThat(status(http.withBasicAuth("alice", "alice"), HttpMethod.GET, "/internal/debug"))
                .isEqualTo(HttpStatus.FORBIDDEN);
        assertThat(status(http.withBasicAuth("admin", "admin"), HttpMethod.GET, "/internal/debug"))
                .isEqualTo(HttpStatus.FORBIDDEN);
    }

    @Test
    @DisplayName("TODO 3: a bug in a public endpoint is a 500 for anonymous callers, not a 401")
    void errorsAreVisible() {
        assertThat(status(http, HttpMethod.GET, "/api/products/999")).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
