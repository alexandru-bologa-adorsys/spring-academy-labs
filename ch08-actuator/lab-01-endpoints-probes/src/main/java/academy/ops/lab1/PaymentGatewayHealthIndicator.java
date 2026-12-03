package academy.ops.lab1;

/**
 * TODO 2: Report the payment gateway's state as a health indicator named "paymentGateway": UP when ping()
 *         succeeds, DOWN (with a detail explaining why) when it doesn't.
 *         Then decide which probe it belongs to. The platform restarts the container when LIVENESS fails, and stops
 *         sending traffic when READINESS fails. Restarting doesn't fix the payment provider.
 *         (The readiness and liveness groups are configured in application.properties.)
 */
public class PaymentGatewayHealthIndicator {
}
