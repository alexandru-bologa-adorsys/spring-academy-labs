package academy.ops.lab2;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.Meter;
import io.micrometer.core.instrument.Timer;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** A plain unit test: an in-memory SimpleMeterRegistry is all you need to test metrics. No Spring context. */
class CheckoutMetricsTest {

    private final SimpleMeterRegistry registry = new SimpleMeterRegistry();
    private final CheckoutService checkout = new CheckoutService(registry, new FakePaymentGateway());

    private static Order order(String id, String customer, String channel, String amount) {
        return new Order(id, customer, channel, new BigDecimal(amount));
    }

    @Test
    @DisplayName("TODO 1: placed orders are counted per channel")
    void countsPerChannel() {
        checkout.place(order("o1", "c1", "web", "10"));
        checkout.place(order("o2", "c2", "web", "20"));
        checkout.place(order("o3", "c3", "mobile", "30"));

        Counter web = registry.find("orders.placed").tag("channel", "web").counter();
        Counter mobile = registry.find("orders.placed").tag("channel", "mobile").counter();
        assertThat(web).isNotNull();
        assertThat(web.count()).isEqualTo(2);
        assertThat(mobile.count()).isEqualTo(1);
    }

    @Test
    @DisplayName("TODO 1: declined orders are not counted as placed")
    void declinedNotCounted() {
        checkout.place(order("o1", "c1", "web", "10"));
        assertThatThrownBy(() -> checkout.place(order("o2", "c1", "web", "5000")));

        assertThat(registry.find("orders.placed").tag("channel", "web").counter())
                .isNotNull()
                .satisfies(c -> assertThat(c.count()).isEqualTo(1));
    }

    @Test
    @DisplayName("TODO 2: payment authorization is timed, with the outcome as a tag")
    void timesAuthorization() {
        checkout.place(order("o1", "c1", "web", "10"));
        assertThatThrownBy(() -> checkout.place(order("o2", "c1", "web", "5000")))
                .isInstanceOf(PaymentDeclinedException.class);

        Timer success = registry.find("payment.authorize").tag("outcome", "success").timer();
        Timer declined = registry.find("payment.authorize").tag("outcome", "declined").timer();
        assertThat(success).isNotNull();
        assertThat(declined).isNotNull();
        assertThat(success.count()).isEqualTo(1);
        assertThat(declined.count()).isEqualTo(1);
    }

    @Test
    @DisplayName("TODO 3: 500 different customers don't create 500 time series")
    void boundedCardinality() {
        for (int i = 0; i < 500; i++) {
            checkout.place(order("o" + i, "customer-" + i, i % 2 == 0 ? "web" : "partner", "10"));
        }
        assertThat(registry.getMeters()).as("number of meters").hasSizeLessThanOrEqualTo(10);
        assertThat(registry.getMeters())
                .flatExtracting(m -> m.getId().getTags())
                .noneMatch(tag -> tag.getKey().toLowerCase().contains("customer"));
    }
}
