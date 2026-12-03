package academy.ops.lab2;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Solution.
 * TODO 1: one counter name, tagged by channel (a small, fixed set of values). Incremented after authorization.
 * TODO 2: a Timer.Sample measures the call; the outcome tag is chosen when it ends. The same exception is rethrown.
 * TODO 3: a tag per customer id creates one time series per customer: unbounded cardinality that grows memory in
 *         the app and in the backend. Per-customer information goes to logs (or traces), not to metric tags.
 */
@Service
public class CheckoutService {

    private static final Logger log = LoggerFactory.getLogger(CheckoutService.class);

    private final MeterRegistry registry;
    private final PaymentGateway gateway;

    public CheckoutService(MeterRegistry registry, PaymentGateway gateway) {
        this.registry = registry;
        this.gateway = gateway;
    }

    public void place(Order order) {
        Timer.Sample sample = Timer.start(registry);
        try {
            gateway.authorize(order);
            sample.stop(registry.timer("payment.authorize", "outcome", "success"));
        } catch (PaymentDeclinedException e) {
            sample.stop(registry.timer("payment.authorize", "outcome", "declined"));
            throw e;
        }
        registry.counter("orders.placed", "channel", order.channel()).increment();
        log.info("Order {} placed for customer {}", order.id(), order.customerId());
    }
}
