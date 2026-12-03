package academy.testing.lab1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;

/**
 * Solution (TODO 2): @MockitoBean adds a Mockito mock of CustomerService to the slice's context. Mocks are reset
 * after each test. Unstubbed, find(7) would return null rather than Optional.empty(), so stub both cases.
 */
@WebMvcTest(CustomerController.class)
class CustomerControllerTest {

    @Autowired MockMvcTester mvc;
    @MockitoBean CustomerService customers;

    @Test
    @DisplayName("TODO 2: an existing customer is returned as JSON")
    void existing() {
        given(customers.find(42)).willReturn(Optional.of(new CustomerDto(42, "ana@shop.test", "Ana")));

        assertThat(mvc.get().uri("/customers/42"))
                .hasStatus(HttpStatus.OK)
                .bodyJson()
                .hasPathSatisfying("$.email", v -> v.assertThat().isEqualTo("ana@shop.test"))
                .hasPathSatisfying("$.name", v -> v.assertThat().isEqualTo("Ana"));
    }

    @Test
    @DisplayName("TODO 2: an unknown customer is a 404")
    void unknown() {
        given(customers.find(7)).willReturn(Optional.empty());

        assertThat(mvc.get().uri("/customers/7")).hasStatus(HttpStatus.NOT_FOUND);
    }
}
