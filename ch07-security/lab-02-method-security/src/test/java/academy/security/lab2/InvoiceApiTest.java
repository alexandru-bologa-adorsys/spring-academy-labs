package academy.security.lab2;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@AutoConfigureMockMvc
class InvoiceApiTest {

    @Autowired MockMvcTester mvc;

    @Test
    @DisplayName("Anonymous callers get 401 (guard: passes now, must keep passing)")
    void anonymous() {
        assertThat(mvc.get().uri("/invoices/1")).hasStatus(HttpStatus.UNAUTHORIZED);
    }

    @Test
    @WithMockUser(username = "alice")
    @DisplayName("Unknown invoices are 404 (guard: passes now, must keep passing)")
    void unknown() {
        assertThat(mvc.get().uri("/invoices/99")).hasStatus(HttpStatus.NOT_FOUND);
    }

    @Test
    @WithMockUser(username = "alice")
    @DisplayName("TODO 3: a forbidden payout is a 403 over HTTP")
    void forbiddenIs403() {
        assertThat(mvc.post().uri("/invoices/1/payout")).hasStatus(HttpStatus.FORBIDDEN);
    }

    @Test
    @WithMockUser(username = "alice")
    @DisplayName("TODO 3: reading someone else's invoice is a 403 over HTTP")
    void othersInvoiceIs403() {
        assertThat(mvc.get().uri("/invoices/2")).hasStatus(HttpStatus.FORBIDDEN);
    }
}
