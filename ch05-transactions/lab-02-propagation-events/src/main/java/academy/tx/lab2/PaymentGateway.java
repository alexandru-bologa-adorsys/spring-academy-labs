package academy.tx.lab2;

import org.springframework.stereotype.Component;

/**
 * A fake payment provider: it declines every customer whose name starts with "broke".
 */
@Component
public class PaymentGateway {

    public void charge(String customer, long amountCents) {
        if (customer.startsWith("broke")) {
            throw new PaymentDeclinedException(customer);
        }
    }
}
