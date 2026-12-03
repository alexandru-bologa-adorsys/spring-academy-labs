package academy.testing.lab2;

import org.springframework.stereotype.Component;

/** Talks to the real payment provider. Tests replace it with a mock. */
@Component
public class PaymentGateway {
    public boolean charge(String orderId, long cents) {
        throw new IllegalStateException("No real payments in tests!");
    }
}
