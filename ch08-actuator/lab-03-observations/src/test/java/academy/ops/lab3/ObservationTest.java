package academy.ops.lab3;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Tag;
import io.micrometer.core.instrument.Timer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.actuate.observability.AutoConfigureObservability;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureObservability
@Import(PricingObservationProbe.class)
class ObservationTest {

    @Autowired PricingService pricing;
    @Autowired MeterRegistry meters;

    @Test
    @DisplayName("Quotes are correct (guard: passes now, must keep passing)")
    void quote() {
        assertThat(pricing.quote(new Basket("b-1", "RON", new BigDecimal("100")))).isEqualByComparingTo("121.00");
    }

    @Test
    @DisplayName("TODO 1: each quote is timed as pricing.quote, tagged with the currency")
    void quoteIsObserved() {
        pricing.quote(new Basket("b-2", "EUR", new BigDecimal("10")));
        pricing.quote(new Basket("b-3", "EUR", new BigDecimal("20")));

        Timer timer = meters.find("pricing.quote").tag("currency", "EUR").timer();
        assertThat(timer).as("timer pricing.quote{currency=EUR}").isNotNull();
        assertThat(timer.count()).isGreaterThanOrEqualTo(2);
    }

    @Test
    @DisplayName("TODO 2: the basket id is recorded, but never as a metric tag")
    void basketIdIsNotATag() {
        pricing.quote(new Basket("b-4", "EUR", new BigDecimal("10")));

        assertThat(meters.find("pricing.quote").timers()).as("pricing.quote timers").isNotEmpty()
                .allSatisfy(t -> assertThat(t.getId().getTags()).extracting(Tag::getKey).doesNotContain("basket.id"));
        assertThat(PricingObservationProbe.lastBasketId()).isEqualTo("b-4");
    }

    @Test
    @DisplayName("TODO 3: calls to the rates service show up in http.client.requests")
    void clientCallsAreObserved() {
        pricing.quote(new Basket("b-5", "EUR", new BigDecimal("10")));

        assertThat(meters.find("http.client.requests").timers()).as("http.client.requests timers").isNotEmpty();
    }
}
