package academy.boot.lab3;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;

/** Pins down the JSON contract of the API, using the ObjectMapper that Spring MVC would use. */
@SpringBootTest
class JsonContractTest {

    @Autowired ObjectMapper mapper;

    private final OrderView order = new OrderView("o-1", Money.of("12.50", "EUR"),
            Instant.parse("2026-12-03T10:15:30Z"), null);

    @Test
    @DisplayName("Money is written as \"12.50 EUR\" (guard: passes now, must keep passing)")
    void moneyFormat() throws Exception {
        assertThat(mapper.writeValueAsString(Money.of("12.50", "EUR"))).isEqualTo("\"12.50 EUR\"");
    }

    @Test
    @DisplayName("TODO 1: timestamps are written as ISO-8601 strings")
    void isoDates() throws Exception {
        assertThat(mapper.writeValueAsString(order)).contains("\"2026-12-03T10:15:30Z\"");
    }

    @Test
    @DisplayName("TODO 1: unknown fields sent by newer clients are ignored")
    void lenientReading() throws Exception {
        NewOrder read = mapper.readValue("""
                {"customerId":"c-1","sku":"KB-1","quantity":2,"channel":"mobile"}""", NewOrder.class);
        assertThat(read.quantity()).isEqualTo(2);
    }

    @Test
    @DisplayName("TODO 2: null fields are left out")
    void noNulls() throws Exception {
        assertThat(mapper.writeValueAsString(order)).doesNotContain("note");
    }

    @Test
    @DisplayName("TODO 3: property names use snake_case")
    void snakeCase() throws Exception {
        assertThat(mapper.writeValueAsString(order)).contains("\"placed_at\"").doesNotContain("placedAt");
    }
}
