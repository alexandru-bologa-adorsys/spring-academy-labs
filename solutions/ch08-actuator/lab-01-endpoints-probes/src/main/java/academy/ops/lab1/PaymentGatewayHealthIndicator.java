package academy.ops.lab1;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

/**
 * Solution (TODO 2). The bean name "paymentGatewayHealthIndicator" gives the indicator name "paymentGateway".
 * It is part of the readiness group only (see application.properties), so an outage takes the instance out of
 * the load balancer without restarting it. Keep health checks cheap: they run on every probe call.
 */
@Component
public class PaymentGatewayHealthIndicator implements HealthIndicator {

    private final PaymentGatewayClient gateway;

    public PaymentGatewayHealthIndicator(PaymentGatewayClient gateway) {
        this.gateway = gateway;
    }

    @Override
    public Health health() {
        return gateway.ping()
                ? Health.up().build()
                : Health.down().withDetail("reason", "payment provider not reachable").build();
    }
}
