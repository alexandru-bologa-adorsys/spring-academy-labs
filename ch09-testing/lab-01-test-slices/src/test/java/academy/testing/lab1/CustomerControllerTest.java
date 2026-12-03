package academy.testing.lab1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * TODO 2: This slice only contains the web layer, so the controller's CustomerService is missing.
 *         Replace it with a Mockito mock in the context (Spring Framework 6.2: @MockitoBean), and stub it in each
 *         test so the assertions below pass. Don't change the assertions.
 */
@WebMvcTest(CustomerController.class)
class CustomerControllerTest {

    @Autowired MockMvcTester mvc;

    @Test
    @DisplayName("TODO 2: an existing customer is returned as JSON")
    void existing() {
        assertThat(mvc.get().uri("/customers/42"))
                .hasStatus(HttpStatus.OK)
                .bodyJson()
                .hasPathSatisfying("$.email", v -> v.assertThat().isEqualTo("ana@shop.test"))
                .hasPathSatisfying("$.name", v -> v.assertThat().isEqualTo("Ana"));
    }

    @Test
    @DisplayName("TODO 2: an unknown customer is a 404")
    void unknown() {
        assertThat(mvc.get().uri("/customers/7")).hasStatus(HttpStatus.NOT_FOUND);
    }
}
