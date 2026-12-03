package academy.ops.lab1;

import org.springframework.stereotype.Component;

/** Talks to the payment provider. Checkout can't work without it. The tests switch it on and off. */
@Component
public class PaymentGatewayClient {

    private volatile boolean reachable = true;

    public boolean ping() {
        return reachable;
    }

    public void setReachable(boolean reachable) {
        this.reachable = reachable;
    }
}
