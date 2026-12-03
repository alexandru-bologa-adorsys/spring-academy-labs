package academy.ops.lab2;

import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Service;

/**
 * Business metrics for the checkout, so the team can graph and alert on them.
 *
 * TODO 1: Count placed orders in a counter "orders.placed", tagged with the order's channel.
 *         Only count orders whose payment was authorized.
 *
 * TODO 2: Time every call to gateway.authorize(...) with a timer "payment.authorize", tagged
 *         outcome=success or outcome=declined. A declined payment must still reach the caller as the same exception.
 *         (Look at Timer.Sample, or Timer.builder(...).register(registry).record(...).)
 *
 * TODO 3: The line marked below brought down the metrics backend last month. Why? Remove the problem but keep
 *         the information available for support (a log line is fine).
 */
@Service
public class CheckoutService {

    private final MeterRegistry registry;
    private final PaymentGateway gateway;

    public CheckoutService(MeterRegistry registry, PaymentGateway gateway) {
        this.registry = registry;
        this.gateway = gateway;
    }

    public void place(Order order) {
        gateway.authorize(order);
        registry.counter("orders.by.customer", "customerId", order.customerId()).increment();   // TODO 3
    }
}
