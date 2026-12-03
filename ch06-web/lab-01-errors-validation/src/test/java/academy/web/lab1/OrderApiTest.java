package academy.web.lab1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import static org.assertj.core.api.Assertions.assertThat;

@WebMvcTest(OrderController.class)
@Import(OrderService.class)
class OrderApiTest {

    @Autowired MockMvcTester mvc;

    @Test
    @DisplayName("A valid order is created: 201 with a Location header")
    void createsOrder() {
        assertThat(mvc.post().uri("/orders").contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"customerId":"c-1","lines":[{"sku":"KB-1","quantity":2}]}"""))
                .hasStatus(HttpStatus.CREATED)
                .headers().containsHeader("Location");
    }

    @Test
    @DisplayName("TODO 1: an order without a customer or lines is rejected with 400")
    void rejectsInvalidOrder() {
        assertThat(mvc.post().uri("/orders").contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"customerId":" ","lines":[]}"""))
                .hasStatus(HttpStatus.BAD_REQUEST);
    }

    @Test
    @DisplayName("TODO 1: a line with quantity 0 is rejected with 400")
    void rejectsInvalidLine() {
        assertThat(mvc.post().uri("/orders").contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"customerId":"c-1","lines":[{"sku":"KB-1","quantity":0}]}"""))
                .hasStatus(HttpStatus.BAD_REQUEST);
    }

    @Test
    @DisplayName("TODO 2: an unknown order gives a 404 Problem Detail with the orderId")
    void notFoundIsProblemDetail() {
        assertThat(mvc.get().uri("/orders/4711"))
                .hasStatus(HttpStatus.NOT_FOUND)
                .hasContentType(MediaType.APPLICATION_PROBLEM_JSON)
                .bodyJson()
                .hasPathSatisfying("$.title", v -> v.assertThat().isEqualTo("Order not found"))
                .hasPathSatisfying("$.detail", v -> v.assertThat().isEqualTo("Order 4711 does not exist"))
                .hasPathSatisfying("$.orderId", v -> v.assertThat().isEqualTo(4711));
    }

    @Test
    @DisplayName("TODO 3: validation errors list each invalid field")
    void validationErrorsListFields() {
        assertThat(mvc.post().uri("/orders").contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"customerId":"","lines":[]}"""))
                .hasStatus(HttpStatus.BAD_REQUEST)
                .hasContentType(MediaType.APPLICATION_PROBLEM_JSON)
                .bodyJson()
                .hasPathSatisfying("$.errors.customerId", v -> v.assertThat().isNotNull())
                .hasPathSatisfying("$.errors.lines", v -> v.assertThat().isNotNull());
    }

    @Test
    @DisplayName("TODO 3: malformed JSON also gets a Problem Detail")
    void malformedJson() {
        assertThat(mvc.post().uri("/orders").contentType(MediaType.APPLICATION_JSON).content("{\"customerId\":"))
                .hasStatus(HttpStatus.BAD_REQUEST)
                .hasContentType(MediaType.APPLICATION_PROBLEM_JSON);
    }
}
