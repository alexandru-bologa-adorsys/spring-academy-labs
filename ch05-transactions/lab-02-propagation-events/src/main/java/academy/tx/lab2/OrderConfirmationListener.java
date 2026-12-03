package academy.tx.lab2;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class OrderConfirmationListener {

    private final Mailer mailer;
    private final AuditService audit;

    public OrderConfirmationListener(Mailer mailer, AuditService audit) {
        this.mailer = mailer;
        this.audit = audit;
    }

    /**
     * TODO 2: Customers whose payment was declined still receive a confirmation email.
     *  - When exactly does this listener run today, relative to the order transaction?
     *  - Make it run only once the order has really been committed.
     *
     * TODO 3 (think, then verify): this listener also writes an audit entry. Once TODO 2 is done,
     *  the transaction has already committed when we get here.
     *  - Where does that audit write go? Would it be saved if AuditService.record() still used
     *    the default propagation (REQUIRED)? Try it: revert TODO 1 temporarily and run the tests.
     */
    @EventListener
    public void on(OrderPlacedEvent event) {
        mailer.send(event.customer(), "Your order " + event.orderId() + " is confirmed");
        audit.record("Confirmation sent for order " + event.orderId());
    }
}
