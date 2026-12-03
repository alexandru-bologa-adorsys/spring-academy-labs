package academy.tx.lab2;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * This class is correct. Read it to understand the flow, but you should not need to change it.
 */
@Service
public class OrderService {

    private final PurchaseOrderRepository orders;
    private final AuditService audit;
    private final PaymentGateway payments;
    private final ApplicationEventPublisher events;

    public OrderService(PurchaseOrderRepository orders, AuditService audit,
                        PaymentGateway payments, ApplicationEventPublisher events) {
        this.orders = orders;
        this.audit = audit;
        this.payments = payments;
        this.events = events;
    }

    @Transactional
    public PurchaseOrder placeOrder(String customer, long totalCents) {
        audit.record("Order attempt by " + customer);

        PurchaseOrder order = orders.save(new PurchaseOrder(customer, totalCents));
        events.publishEvent(new OrderPlacedEvent(order.getId(), customer));

        payments.charge(customer, totalCents);   // may throw PaymentDeclinedException
        order.markPaid();
        return order;
    }
}
