package academy.ops.lab2;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/** Declines everything above 1000. Good enough to run the app locally. */
@Component
public class FakePaymentGateway implements PaymentGateway {
    @Override
    public void authorize(Order order) {
        if (order.amount().compareTo(new BigDecimal("1000")) > 0) {
            throw new PaymentDeclinedException("Amount too high for " + order.id());
        }
    }
}
