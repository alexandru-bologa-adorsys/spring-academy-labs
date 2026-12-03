package academy.tx.lab2;

import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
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
     * SOLUTION 2: a plain @EventListener runs synchronously inside publishEvent(), that is, in the
     * middle of the order transaction and before the payment is even charged. AFTER_COMMIT defers
     * the call until the transaction has committed, and drops it if the transaction rolls back.
     *
     * SOLUTION 3: in AFTER_COMMIT the old transaction's resources are still bound to the thread,
     * but it has already committed. A REQUIRED write "joins" it and is never committed: it is
     * silently lost. That is why the write must go to REQUIRES_NEW (AuditService does that since
     * TODO 1). Spring 6.1+ even rejects a @Transactional REQUIRED listener method for this reason.
     */
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void on(OrderPlacedEvent event) {
        mailer.send(event.customer(), "Your order " + event.orderId() + " is confirmed");
        audit.record("Confirmation sent for order " + event.orderId());
    }
}
