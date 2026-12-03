package academy.testing.lab2;

import org.springframework.stereotype.Service;

@Service
public class CheckoutService {

    private final PaymentGateway payments;
    private final Mailer mailer;

    public CheckoutService(PaymentGateway payments, Mailer mailer) {
        this.payments = payments;
        this.mailer = mailer;
    }

    public boolean checkout(String orderId, String email, long cents) {
        boolean paid = payments.charge(orderId, cents);
        if (paid) {
            mailer.send(email, "Thanks for order " + orderId);
        }
        return paid;
    }
}
